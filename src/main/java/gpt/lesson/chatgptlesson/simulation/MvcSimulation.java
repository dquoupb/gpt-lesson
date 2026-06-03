package gpt.lesson.chatgptlesson.simulation;

import gpt.lesson.chatgptlesson.controller.ArticleController;
import gpt.lesson.chatgptlesson.repository.ArticleRepository;
import gpt.lesson.chatgptlesson.service.ArticleService;

/**
 * <DispathcerServlet&HandlerMapping이 요청을 처리하는 과정을 확인할 수 있는></DispathcerServlet&HandlerMapping이>
 * 실제 DispatcherServlet은 어노테이션이 등록된 클래스/메서드를 스캔하여 그에 해당하는 메서드들을 매핑&등록한 후,
 * 이후에 해당 컨트롤러의 메서드가 호출되면 그에 해당하는 컨트롤러를 매핑해준다.
 *
 * 여기 샘플에서는 이 과정을 이해하기 위한 간단한 샘플로, 직접 어노테이션을 스캔하여 등록하는 과정 대신
 * 직접 register하는 부분이 있다.
 *
 * register를 통해 handlerMapping에 controller의 메서드, http 메서드, url 패턴을 등록한다.
 */
public class MvcSimulation {
    public static void main(String[] args) throws Exception {
        ArticleRepository articleRepository = new ArticleRepository();
        ArticleService articleService = new ArticleService(articleRepository);
        ArticleController articleController = new ArticleController(articleService);

        SimpleHandlerMapping handlerMapping = new SimpleHandlerMapping();

        handlerMapping.register(
                "GET",
                "/api/articles",
                new HandlerMethod(
                        articleController,
                        ArticleController.class.getMethod("findAll")
                )
        );

        handlerMapping.register(
                "GET",
                "/api/article/{id}",
                new HandlerMethod(
                        articleController,
                        ArticleController.class.getMethod("findById", Long.class)
                )
        );

        SimpleDispatcherServlet dispatcherServlet =
                new SimpleDispatcherServlet(handlerMapping);

        dispatcherServlet.service("GET", "/api/articles");
        System.out.println("-------------------------------------------------");
        dispatcherServlet.service("GET", "/api/articles/1");
    }
}
