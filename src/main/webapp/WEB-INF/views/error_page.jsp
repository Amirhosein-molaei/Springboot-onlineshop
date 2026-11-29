<%--
  Created by IntelliJ IDEA.
  User: Molaee
  Date: 4/2/2024
  Time: 9:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@include file="/WEB-INF/views/template/header.jsp" %>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<div class="container-wrapper">

    <div class="container">
        <section>
            <div class="jumbotron">
                <div class="container">

                    <c:if test="${not empty customError}">

                        <h1>${customError.message}</h1>

                    </c:if>


                </div>
            </div>
        </section>


        <section class="container" >


            <p>
                <a href="<spring:url value="/product/productList" />" class="btn btn-default">Products</a>

            </p>


        </section>
    </div>

</div>

<%@include file="/WEB-INF/views/template/footer.jsp" %>
