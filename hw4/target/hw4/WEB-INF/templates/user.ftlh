<#-- @ftlvariable name="handle" type="java.lang.String" -->
<#-- @ftlvariable name="user_id" type="java.lang.Long" -->

<#import "./common.ftlh" as c>

<@c.cssLinks>
    <link rel="stylesheet" href="/css/user.css">
</@c.cssLinks>

<@c.page>

    <#if handle??>
        <#assign u = c.findBy(users, "handle", handle)!/>
    <#elseif user_id?? && user_id?is_number >
        <#assign u = c.findBy(users, "id", user_id)!/>
    <#else>
        <#assign u=""/>
    </#if>

    <#if u?has_content>
        <div class = "user-box">
            <div class = "user-info">
                <div class = "user-name">
                    <@c.userlink u/>
                </div>
                <#assign parameters =["id", "handle", "name"]/>
                <ul>
                    <#list parameters as p>
                        <li> ${p}: ${u[p]} </li>
                    </#list>
                    <#assign postsCnt = c.counter(posts, "user_id", u.id)/>
                    <li>posts: <@c.userPostsLink u "${postsCnt}"/></li>
                </ul>
            </div>
            <a href="#" class = "user-image"><img alt="User pic" title="User pic" src="/img/no-title.jpg"></a>
        </div>
    <#else>
        No such user
    </#if>

    <#assign u_prev = c.nextPrevFind(users, u, -1)!/>
    <#assign u_next = c.nextPrevFind(users, u, 1)!/>


    <div class = "navigation">
        <#if u?has_content>
            <#if u_prev?has_content>
            <@c.userlink u_prev "←" true/>
            <#else> <div class = "arrow">←</div>
            </#if>
            <#if u_next?has_content>
                <@c.userlink u_next "→" true/>
            <#else> <div class = "arrow">→</div>
            </#if>
        </#if>
    </div>
</@c.page>