<#import "./common.ftlh" as c>

<@c.cssLinks>
    <link rel="stylesheet" href="/css/users.css">
</@c.cssLinks>

<@c.page>
    <div class="datatable">
        <div class="caption">Users</div>
        <table>
            <thead>
            <tr>
                <#assign parameters =["Id", "Handle", "Name"]/>
                <#list parameters as p>
                    <td> ${p} </td>
                </#list>
            </tr>
            </thead>
            <tbody>
            <#list users as u>
                <tr>
                    <td>${u.id}</td>
                    <td> <@c.userlink u/> </td>
                    <td>${u.name}</td>
                </tr>
            </#list>
            </tbody>
        </table>
    </div>
</@c.page>