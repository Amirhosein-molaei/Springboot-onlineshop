<%--
  Created by IntelliJ IDEA.
  User: Molaee
  Date: 4/9/2024
  Time: 8:48 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@include file="/WEB-INF/views/template/header.jsp" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<jsp:useBean id="now" class="java.util.Date"/>


<div class="container-wrapper">

    <div class="container">

        <div class="page-header title">
            <h1>Order</h1>

            <p class="lead">Order confirmation</p>
        </div>


        <div class="container">

            <div class="row">


                <form:form modelAttribute="order" class="form-horizontal">

                    <div class="well col-xs-10 col-sm-10 col-md-6 col-xs-offset-1 col-sm-offset-1 col-md-offset-3">


                        <div class="text-center">
                            <h1>Receipt</h1>
                        </div>

                        <div class="row">
                            <div class="col-xs-6 col-sm-6 col-md-6">
                                <address>
                                    <strong>Shipping Address</strong><br/>
                                        ${order.card.customer.shippingAddress.streetName}
                                    <br/>

                                        ${order.card.customer.shippingAddress.apartmentNumber}
                                    <br/>


                                        ${order.card.customer.shippingAddress.city},${order.card.customer.shippingAddress.state}
                                    <br/>


                                        ${order.card.customer.shippingAddress.country},${order.card.customer.shippingAddress.zipCode}
                                    <br/>


                                </address>
                            </div>

                            <div class="col-xs-6 col-sm-6 col-md-6 text-right">
                                <p>Shipping Date: <fmt:formatDate type="date" value="${now}"/></p>
                            </div>

                        </div>


                        <div class="row">
                            <div class="col-xs-6 col-sm-6 col-md-6">
                                <address>
                                    <strong>Billing Address</strong><br/>
                                        ${order.card.customer.billingAddress.streetName}
                                    <br/>

                                        ${order.card.customer.billingAddress.apartmentNumber}
                                    <br/>


                                        ${order.card.customer.billingAddress.city},${order.card.customer.billingAddress.state}
                                    <br/>


                                        ${order.card.customer.billingAddress.country},${order.card.customer.billingAddress.zipCode}
                                    <br/>


                                </address>
                            </div>
                        </div>


                        <div class="row">

                            <table class="table table-hover">

                                <thead>
                                <tr>
                                    <th>Product</th>
                                    <th>#</th>
                                    <th class="text-center">Price</th>
                                    <th class="text-center">Total</th>
                                </tr>

                                </thead>

                                <tbody>

                                <c:forEach var="cardItem" items="${order.card.cardItems}">
                                    <tr>
                                        <td class="col-md-9"><em>${cardItem.product.productName}</em></td>
                                        <td class="col-md-1" style="text-align:center"> ${cardItem.quantity} </td>
                                        <td class="col-md-1"
                                            style="text-align:center"> ${cardItem.product.productPrice} </td>
                                        <td class="col-md-1" style="text-align:center"> ${cardItem.totalPrice} </td>
                                    </tr>
                                </c:forEach>
                                <tr>
                                    <td></td>
                                    <td></td>
                                    <td class="text-right">
                                        <h4>
                                            <string> Grand Total:</string>
                                        </h4>
                                    </td>
                                    <td class="text-center text-danger">
                                        <h4><strong>${order.card.grandTotal}</strong></h4>
                                    </td>
                                </tr>
                                </tbody>
                            </table>
                        </div>


                        <!-- _flowExecutionKey =indicate this is part of our work flow -->
                        <input type="hidden" name="_flowExecutionKey">

                        <br/><br/>

                        <button class="btn btn-default" name="_eventId_backToCollectShippingDetail">Back</button>
                        <!-- -eventId_customerInfoCollected = transaction result when clicked -->
                        <input type="submit" value="Submit Order" class="btn btn-default"
                               name="_eventId_orderConfirmed">
                        <button class="btn btn-default" name="_eventId_cancel">Cancel</button>
                    </div>
                </form:form>
            </div>
        </div>
<%@include file="/WEB-INF/views/template/footer.jsp" %>
