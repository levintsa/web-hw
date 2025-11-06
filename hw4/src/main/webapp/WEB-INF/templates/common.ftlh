<#macro page>
    <!DOCTYPE html>
    <html lang="ru">
    <head>
        <meta charset="UTF-8">
        <title>Codeforces</title>
        <@cssLinks/>
    </head>
    <body>
    <@header/>
    <div class="middle">
        <@sidebar/>
        <main>
            <#nested/>
        </main>
    </div>
    <@footer/>
    </body>
    </html>
</#macro>

<#macro cssLinks>
    <link rel="stylesheet" href="/css/normalize.css">
    <link rel="stylesheet" href="/css/style.css">
    <#nested/>
    <link rel="icon" href="/favicon.ico">
</#macro>

<#macro header>
    <header>
        <a href="#" class="logo"><img alt="Codeforces" title="Codeforces"
                                      src="/img/codeforces-logo-with-telegram.png"></a>
        <div class="languages">
            <a href="#"><img alt="In English" title="In English"
                             src="/img/gb.png"></a>
            <a href="#"><img alt="In Russian" title="In Russian"
                             src="/img/ru.png"></a>
        </div>
        <div class="enter-or-register-box">
            <#if user??>
                <@userlink user user.name, true/>
                |
                <a href="/logout">Logout</a>
            <#else>
                <a href="/enter">Enter</a>
                |
                <a href="/register">Register</a>
            </#if>
        </div>
        <nav>
            <#assign items=[
            {"href": "/index", "name": "Home"},
            {"href": "/misc/help", "name": "Help"},
            {"href": "/contests", "name": "Contests"},
            {"href": "/users", "name": "Users"}
            ]/>
            <ul>
                <#list items as item>
                    <li>
                        <a
                        <#if uri == item.href>
                           class="current-page"
                        </#if>
                           href="${item.href}">${item.name}</a>
                    </li>
                </#list>
            </ul>
        </nav>
    </header>
</#macro>

<#macro sidebar postsNumber=3>
    <aside>
        <#list posts as post>
            <#if post_index ==postsNumber> <#break>
            <#else>
                <section>
                <div class="header">Post # ${post.id}</div>
                <@singlePost post true true/>
                <div class="footer">
                    <@postLink post/>
                </div>
            </section>
            </#if>
        </#list>
    </aside>
</#macro>

<#macro footer>
    <footer>
        2010-2021 &copy; by Mike Mirzayanov
    </footer>
</#macro>

<#macro userlink user text=user.handle nameOnly=false>
    <a  <#if !nameOnly> class="user-handle" style="color: ${user.color}"</#if>
        href="/user?handle=${user.handle}" >${text}</a>
</#macro>

<#macro postLink post text="View all">
    <a href="/post?post_id=${post.id}">${text}</a>
</#macro>

<#macro userPostsLink user text>
    <a href="/posts?user_id=${user.id}">${text}</a>
</#macro>

<#assign postCutLength = 350/>

<#macro singlePost post cut=true textOnly=false>
    <#assign author = findBy(users, "id", post.user_id)/>
    <article>
        <#if !textOnly>
            <div class="title">${post.title}</div>
            <#if author?has_content>
                <div class="information">By <@userlink author/></div>
            </#if>
        </#if>
        <div class="body">
            <p>
                <#if cut && (post.text?length >= postCutLength)> ${post.text?substring(0, postCutLength)}...
                <#else> ${post.text}
                </#if>
            </p>
        </div>
    </article>
</#macro>

<#function findBy items key value>
    <#list items as item>
        <#if item[key] == value>
            <#return item/>
        </#if>
    </#list>
</#function>

<#function nextPrevFind items value direction>
    <#list items as item>
        <#if item == value && (item_index + direction >= 0) && (item_index + direction < items?size)>
            <#return items[item_index +direction]/>
        </#if>
    </#list>
</#function>

<#function counter items key value>
    <#assign cnt = 0/>
    <#list items as item>
        <#if item[key] == value>
            <#assign cnt = cnt + 1/>
        </#if>
    </#list>
    <#return cnt/>
</#function>

