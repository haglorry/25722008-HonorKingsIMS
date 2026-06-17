6.4 Reflection: reflection.md
Students must answer the following questions:
1. Which AI tools or models did you use?
ChatGPT, Codex, Gemini.
I use Gemini to understand the requirement, when i go into programming, i consider the prompts given by Gemini is worse than ChatGPT;
I use ChatGPT to give the most prompts to codex, instructing codex how to program.

2. Which prompt was the most useful? Why?
Do not rewrite the entire project. Because it is a big project, the instruction should be tailored to small service or part, completing the big project step by step.
This prompt shows the essence of OOP concept, we program small part, and pool them together to realize a great function.
It is also easy to identify what AI has improved find where the bug is, you can just read one file rather than reading the whole project, which increases the efficiency.

3. Which AI-generated suggestion was wrong, incomplete, or misleading?
   (1) Sometimes the method's name is wrong, i use codex to complete the service part, and use ChatGPT to write a test main function, but ChatGPT may use the different methods or variables name in the main function.
   (2) When i asked codex to initialize the equipment number with 20, its array index is from 0 to 19. but when it calls the display function, it uses index 20 of the array. This caused an IndexOutOfBoundsException.
   (3) Another issue occurs during seting data set, each team only has 4 players, which is less than the requirement given.
   (4) Sometimes it gives me ideas that are difficult for me to understand and realize as i beginner.

4. How did you check whether AI-generated code was correct?
   (1) I build it manually, and use a test main function to examine the code given by AI, in order to ensure it is grammatically right and can realize function required.
   (2) I check the class name, method name.
   (3) I use AI reviewer agent to check it.

5. What bugs did you fix yourself instead of asking AI to fix?
   (1) When i find the issue IndexOutOfBoundsException mentioned in 3.(2), I change how it calls the initialization method. I manually change index 20 to 19 and 9 for each error in order to avoid IndexOutOfBoundsException.
   (2) Once the test main function given by ChatGPT used different method name with code given by codex, i mannually made the method name same.

6. What Java concept did you understand better after using AI?
I understand object-oriented programming better. It was my first time deal with such a big project, know i understand the advantage of OOP in handle big project.
It can be divided into a lot of small part, easy for attribution in a team, debugging, testing and improving.
What's more, i understand inheritance better. It can reduce the repetitive work and improve efficiency.
Furthermore, i understand collections better, because the project uses ArrayList for players, heroes and so on.

7. What Java concept are you still unsure about?
I still unsure about File I/O. although i made a basic data persistence function, i still don't know how to apply it in big project. 

8. Did AI make the project easier, harder, or both? Explain.
I think AI made the project easier. Because it can follow your instruction and program fast. And it uses easier method to solve the question. 
What makes it hard is that how to make a clear and accurate instruction. But now, AI can help you make prompt, making it easier programming.
What's more, another hard issue is the safety and reliability, but if you can understand and check for wrong, it will de addressed. Whatever, checking is easies than programming manually i think.

9. Which parts of the final project were mainly written by you?
I analyze the requirement myself and come uo with the main idea of the whole project.
I design the menu and set the database for initialization.
I also make the plan and decide the project order. I also test each part of the service.
I check the code given by AI, rewrite the wrong data or name mismatch.



10. Which parts were mainly generated or heavily assisted by AI?
The service part, and some prompt records.