<#-- @ftlvariable name="post_id" type="java.lang.String" -->
<#import "./common.ftlh" as c>

<@c.cssLinks>
    <link rel="stylesheet" href="/css/index.css">
</@c.cssLinks>

<#if post_id?? && post_id?is_number>
    <#assign p = c.findBy(posts, "id", post_id)!/>
</#if>

<@c.page>
    <#if p?has_content>
        <@c.singlePost p false/>
    <#else> No such post
    </#if>

</@c.page>