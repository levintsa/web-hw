<#import "./common.ftlh" as c>

<@c.cssLinks>
    <link rel="stylesheet" href="/css/index.css">
</@c.cssLinks>

<@c.page>
    <#list posts?reverse as post>
        <@c.singlePost post/>
    </#list>
</@c.page>
