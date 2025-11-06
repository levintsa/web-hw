<#-- @ftlvariable name="user_id" type="java.lang.Long" -->
<#import "./common.ftlh" as c>

<@c.cssLinks>
    <link rel="stylesheet" href="/css/index.css">
</@c.cssLinks>

<#if user_id?? && user_id?is_number>
    <#assign user = c.findBy(users, "id", user_id)>
</#if>

<@c.page>
    <#if user?has_content>
        <#list posts?reverse?filter(post -> post.user_id == user.id) as post>
            <@c.singlePost post/>
        </#list>
    <#else> No such user
    </#if>

</@c.page>
