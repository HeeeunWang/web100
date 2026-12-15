<%@ page contentType="text/plain; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<% pageContext.setAttribute("pageOnly", "page 스코프 값"); %>
[속성-프로퍼티]
\${post.title}      = ${post.title}
\${post['writer']}  = ${post['writer']}
\${post.notice}     = ${post.notice}
\${tags[0]}         = ${tags[0]}
\${score.kim}       = ${score.kim}
\${score['lee']}    = ${score['lee']}
\${nothing.title}   = ${nothing.title}
[스코프 탐색]
\${siteName}        = ${siteName}
\${applicationScope.siteName} = ${applicationScope.siteName}
\${sessionScope.loginName} = ${sessionScope.loginName}
\${pageOnly}        = ${pageOnly}
[연산자]
\${10 / 4}          = ${10 / 4}
\${10 % 3}          = ${10 % 3}
\${post.views gt 100} = ${post.views gt 100}
\${empty tags}      = ${empty tags}
\${empty nothing}   = ${empty nothing}
\${post.views > 100 ? '인기' : '보통'} = ${post.views > 100 ? '인기' : '보통'}
\${'EL' += '과 JSTL'} = ${'EL' += '과 JSTL'}
[요청 정보]
\${param.q}         = ${param.q}
\${paramValues.tag[1]} = ${paramValues.tag[1]}
\${pageContext.request.contextPath} = ${pageContext.request.contextPath}