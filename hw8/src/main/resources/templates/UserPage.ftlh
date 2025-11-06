<#import "commons.ftlh" as c>

<@c.page>
    <#if user?has_content>
        <div class = "user info">
            <div class="id">Id: ${user.id}</div>
            <div class="login">Login: ${user.login}</div>
            <div class="creationTime">Created: ${user.creationTime}</div>
        </div>
    <#else>
        No such user
    </#if>
</@c.page>