package ru.itmo.web.hw4.util;

import ru.itmo.web.hw4.model.Post;
import ru.itmo.web.hw4.model.User;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class DataUtil {
    private static final List<User> USERS = Arrays.asList(
            new User(1, "MikeMirzayanov", "Mike Mirzayanov", User.Color.RED),
            new User(6, "pashka", "Pavel Mavrin", User.Color.GREEN),
            new User(9, "geranazavr555", "Georgiy Nazarov", User.Color.BLUE),
            new User(11, "tourist", "Gennady Korotkevich", User.Color.RED)
    );

    private static final List<Post> POSTS = Arrays.asList(
            new Post(1, "Hello", "Hello Codeforces!", 1),
            new Post(2, "Yandex Cup 2024!", "Hello Codeforces!\n" +
                    "We are delighted to invite you to participate in Yandex Cup 2024! Yandex Cup is a championship in six different tracks:\n" +
                    "Algorithm\n" +
                    "Backend\n" +
                    "Analytics\n" +
                    "Mobile development (iOS and Android tracks)\n" +
                    "Frontend\n" +
                    "Machine Learning (Self-Driving Cars and Music information retrieval tracks)\n" +
                    "This year, as a pilot project, we are inviting schoolchildren (so far only from Russia) to participate in the Algorithm and Analytics tracks.\n" +
                    "The championship consists of three stages.", 11),
            new Post(3, "Codeforces Round #977", "Halo, Codeforces! Ape kabar kitak? Nyi deu sit bau maang? \uD83D\uDE0D \uD83D\uDE0D\n" +
                    "COMPFEST 16 is happy to invite you to participate in Codeforces Round 977 (Div. 2, based on COMPFEST 16 - Final Round) on Sunday, October 6, 2024 at 09:05. The round will be rated. You will be given 2 hours to solve 5 problems, 2 of them will have subtasks.", 6),
            new Post(4, "Rule Restricting the Use of AI [revision 2024-09-14]", "It seems that neural networks are working technological wonders. Not long ago, they struggled with even the simplest tasks in our competitions, but now they are reaching new heights that cannot be overlooked.\n" +
                    "\n" +
                    "There is reason to believe that progress will continue, and we can expect further advancements in neural networks within the realm of programming competitions.\n" +
                    "\n" +
                    "For this reason, we are explicitly limiting the use of AI-based systems (such as various models like GPT, Gemini, Gemma, Llama, Claude, and others) for solving programming problems.\n" +
                    "\n" +
                    "However, we recognize that AI can be a valuable tool for learning and coding assistance, so we aim to establish clear boundaries for its use.\n" +
                    "\n" +
                    "Application of this Rule:\n" +
                    "This rule applies strictly to in-contest participation. This includes both registered contestants and out-of-competition participants in any rated Codeforces round. If a round is unrated and this is explicitly stated in the round announcement or rules, the rule will also apply. Outside of such contests, AI tools may be used freely for practice, learning, or non-competitive problem-solving.", 1)
    );

    public static void addData(HttpServletRequest request, Map<String, Object> data) {
        data.put("users", USERS);
        data.put("uri", request.getRequestURI());
        data.put("posts", POSTS);
        for (User user : USERS) {
            if (Long.toString(user.getId()).equals(request.getParameter("logged_user_id"))) {
                data.put("user", user);
            }
        }
    }

}
