<#-- @ftlvariable name="articles" type="ru.itmo.wp.model.domain.Article[]" -->
<#import "commons.ftlh" as c>

<@c.page>
    <div class="articles feed">
        <template>
            <article>
                <div class="title"></div>
                <div class="information"></div>
                <div class="body">
                    <p></p>
                </div>
            </article>
        </template>
        <article class="noData">
            <div>
                No articles
            </div>
        </article>
    </div>


    <script>
        $(function () {
            const $noData = $(".articles .noData");
            $noData.find("div").text("Loading...");
            ajax(
                {
                    action: "findAll"
                },
                function(response) {
                    response["articles"].forEach(function(article) {
                        $noData.hide();
                        const $article = $($(".articles template").prop("content")).clone();
                        $article.find(".title").text(article["title"]);
                        $article.find(".body").html('<p>' + article["text"].replaceAll("\n", "</p><p>") + '</p>');
                        const $info = $article.find(".information");
                        ajax(
                            {
                                action: "findUser",
                                userId: article["userId"]
                            },
                            function (response) {
                                $info.text("By " + response["user"]["login"]);
                            }
                        );
                        $(".articles").append($article);
                    });
                }
            );
        })
    </script>
</@c.page>
