package service;

import model.Player;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileStorageService {
    private GameDataManager manager;
    private String lastMessage;

    public FileStorageService() {
        this(new GameDataManager());
    }

    public FileStorageService(GameDataManager manager) {
        this.manager = manager != null ? manager : new GameDataManager();
        this.lastMessage = "Ready.";
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public String saveSystemSummary(String filePath) {
        if (isEmpty(filePath)) {
            lastMessage = "Save failed. File path is missing.";
            return lastMessage;
        }

        File targetFile = new File(filePath);
        ensureParentDirectoryExists(targetFile);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFile))) {
            writer.write("System Summary");
            writer.newLine();
            writer.write("Player Count: " + getPlayerCount());
            writer.newLine();
            writer.write("Hero Count: " + getHeroCount());
            writer.newLine();
            writer.write("Equipment Count: " + getEquipmentCount());
            writer.newLine();
            writer.write("Team Count: " + getTeamCount());
            writer.newLine();
            writer.write("Match Record Count: " + getMatchRecordCount());
            writer.newLine();

            lastMessage = "System summary saved successfully.";
            return lastMessage;
        } catch (IOException exception) {
            lastMessage = "Save failed. " + exception.getMessage();
            return lastMessage;
        }
    }

    public String savePlayersToCsv(String filePath) {
        if (isEmpty(filePath)) {
            lastMessage = "Save failed. File path is missing.";
            return lastMessage;
        }

        File targetFile = new File(filePath);
        ensureParentDirectoryExists(targetFile);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFile))) {
            writer.write("playerId,playerName,level,username,winRate");
            writer.newLine();

            int exportedCount = 0;

            for (Player player : getPlayers()) {
                if (player == null || isEmpty(player.getId())) {
                    continue;
                }

                writer.write(toCsvValue(player.getId()));
                writer.write(",");
                writer.write(toCsvValue(player.getName()));
                writer.write(",");
                writer.write(String.valueOf(player.getLevel()));
                writer.write(",");
                writer.write(toCsvValue(player.getUsername()));
                writer.write(",");
                writer.write(String.valueOf(player.getWinRate()));
                writer.newLine();
                exportedCount++;
            }

            lastMessage = "Players saved successfully. Exported " + exportedCount + " players.";
            return lastMessage;
        } catch (IOException exception) {
            lastMessage = "Save failed. " + exception.getMessage();
            return lastMessage;
        }
    }

    public String loadPlayersFromCsv(String filePath) {
        if (isEmpty(filePath)) {
            lastMessage = "Load failed. File path is missing.";
            return lastMessage;
        }

        File sourceFile = new File(filePath);

        if (!sourceFile.exists()) {
            lastMessage = "Load failed. File not found.";
            return lastMessage;
        }

        int loadedCount = 0;
        int skippedCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(sourceFile))) {
            String line;
            boolean firstDataRow = true;

            while ((line = reader.readLine()) != null) {
                if (isEmpty(line)) {
                    continue;
                }

                ArrayList<String> columns = parseCsvLine(line);

                if (firstDataRow && isHeaderRow(columns)) {
                    firstDataRow = false;
                    continue;
                }

                firstDataRow = false;

                try {
                    String playerId = getColumn(columns, 0);

                    if (isEmpty(playerId)) {
                        skippedCount++;
                        continue;
                    }

                    if (manager.findPlayerById(playerId) != null) {
                        skippedCount++;
                        continue;
                    }

                    String playerName = getColumn(columns, 1);
                    String levelText = getColumn(columns, 2);
                    String username = getColumn(columns, 3);
                    String winRateText = getColumn(columns, 4);

                    Player player = new Player(playerId.trim(), defaultText(playerName, "Unknown Player"),
                            parseInteger(levelText, 1));

                    if (!isEmpty(username)) {
                        player.setUsername(username.trim());
                    }

                    player.setWinRate(parseDouble(winRateText, 0));

                    if (manager.addPlayer(player)) {
                        loadedCount++;
                    } else {
                        skippedCount++;
                    }
                } catch (Exception exception) {
                    skippedCount++;
                }
            }

            lastMessage = "Loaded " + loadedCount + " players from CSV. Skipped " + skippedCount + " rows.";
            return lastMessage;
        } catch (IOException exception) {
            lastMessage = "Load failed. " + exception.getMessage();
            return lastMessage;
        }
    }

    private int getPlayerCount() {
        return getPlayers().size();
    }

    private int getHeroCount() {
        return manager == null || manager.getHeroes() == null ? 0 : manager.getHeroes().size();
    }

    private int getEquipmentCount() {
        return manager == null || manager.getEquipmentList() == null ? 0 : manager.getEquipmentList().size();
    }

    private int getTeamCount() {
        return manager == null || manager.getTeams() == null ? 0 : manager.getTeams().size();
    }

    private int getMatchRecordCount() {
        return manager == null || manager.getMatchRecords() == null ? 0 : manager.getMatchRecords().size();
    }

    private ArrayList<Player> getPlayers() {
        if (manager == null || manager.getPlayers() == null) {
            return new ArrayList<Player>();
        }

        return manager.getPlayers();
    }

    private void ensureParentDirectoryExists(File targetFile) {
        File parentDirectory = targetFile.getParentFile();

        if (parentDirectory != null && !parentDirectory.exists()) {
            parentDirectory.mkdirs();
        }
    }

    private boolean isHeaderRow(ArrayList<String> columns) {
        if (columns == null || columns.isEmpty()) {
            return false;
        }

        String firstColumn = normalizeHeaderText(getColumn(columns, 0));
        String secondColumn = normalizeHeaderText(getColumn(columns, 1));

        return (firstColumn.equals("playerid") || firstColumn.equals("id"))
                && (secondColumn.equals("playername") || secondColumn.equals("name"));
    }

    private ArrayList<String> parseCsvLine(String line) {
        ArrayList<String> columns = new ArrayList<String>();

        if (line == null) {
            return columns;
        }

        StringBuilder currentValue = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char currentChar = line.charAt(i);

            if (currentChar == '"') {
                if (insideQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    currentValue.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (currentChar == ',' && !insideQuotes) {
                columns.add(currentValue.toString().trim());
                currentValue.setLength(0);
            } else {
                currentValue.append(currentChar);
            }
        }

        columns.add(currentValue.toString().trim());
        return columns;
    }

    private String getColumn(ArrayList<String> columns, int index) {
        if (columns == null || index < 0 || index >= columns.size()) {
            return "";
        }

        return columns.get(index);
    }

    private String defaultText(String value, String defaultValue) {
        if (isEmpty(value)) {
            return defaultValue;
        }

        return value.trim();
    }

    private String normalizeHeaderText(String value) {
        if (value == null) {
            return "";
        }

        return value.trim().replace(" ", "").toLowerCase();
    }

    private int parseInteger(String value, int defaultValue) {
        if (isEmpty(value)) {
            return defaultValue;
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }

    private double parseDouble(String value, double defaultValue) {
        if (isEmpty(value)) {
            return defaultValue;
        }

        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }

    private String toCsvValue(String value) {
        if (value == null) {
            return "";
        }

        String trimmedValue = value.trim();

        if (trimmedValue.contains(",") || trimmedValue.contains("\"") || trimmedValue.contains("\n")
                || trimmedValue.contains("\r")) {
            return "\"" + trimmedValue.replace("\"", "\"\"") + "\"";
        }

        return trimmedValue;
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
