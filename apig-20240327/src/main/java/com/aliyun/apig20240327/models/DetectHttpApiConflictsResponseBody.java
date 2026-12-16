// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class DetectHttpApiConflictsResponseBody extends TeaModel {
    /**
     * <p>The request status code. Ok indicates a successful call. To check whether conflicts are detected, view data.items.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The conflict detection result. You can use items to find existing resources that conflict with the detection target by domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;items&quot;:[{&quot;domainInfo&quot;:{&quot;domainId&quot;:&quot;d-cr62ts5lhtglnum***&quot;,&quot;name&quot;:&quot;api.example.com&quot;},&quot;conflicts&quot;:[{&quot;resourceType&quot;:&quot;HttpApiRoute&quot;,&quot;resourceId&quot;:&quot;api-crdclqllhtggm***&quot;,&quot;resourceName&quot;:&quot;order-service&quot;,&quot;routeInfo&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgrp6a***&quot;,&quot;name&quot;:&quot;list-orders&quot;},&quot;details&quot;:[{&quot;level&quot;:&quot;Critical&quot;,&quot;conflictingMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}},&quot;detectedMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}}}]}]}]}</p>
     */
    @NameInMap("data")
    public DetectHttpApiConflictsResponseBodyData data;

    /**
     * <p>The request-level error message, which can be used to locate the cause when a call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>parameter routeId or restApiConfig should not be empty.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>393E2630-DBE7-5221-AB35-9E740675491A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DetectHttpApiConflictsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DetectHttpApiConflictsResponseBody self = new DetectHttpApiConflictsResponseBody();
        return TeaModel.build(map, self);
    }

    public DetectHttpApiConflictsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DetectHttpApiConflictsResponseBody setData(DetectHttpApiConflictsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DetectHttpApiConflictsResponseBodyData getData() {
        return this.data;
    }

    public DetectHttpApiConflictsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DetectHttpApiConflictsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DetectHttpApiConflictsResponseBodyData extends TeaModel {
        /**
         * <p>The list of conflicts grouped by domain name. Each group lists the resources and rules that conflict under the domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;domainInfo&quot;:{&quot;domainId&quot;:&quot;d-cr62ts5lhtglnum***&quot;,&quot;name&quot;:&quot;api.example.com&quot;},&quot;conflicts&quot;:[{&quot;resourceType&quot;:&quot;HttpApiRoute&quot;,&quot;resourceId&quot;:&quot;api-crdclqllhtggm***&quot;,&quot;resourceName&quot;:&quot;order-service&quot;,&quot;routeInfo&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgrp6a***&quot;,&quot;name&quot;:&quot;list-orders&quot;},&quot;details&quot;:[{&quot;level&quot;:&quot;Critical&quot;,&quot;conflictingMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}},&quot;detectedMatch&quot;:{&quot;match&quot;:{&quot;path&quot;:{&quot;type&quot;:&quot;Exact&quot;,&quot;value&quot;:&quot;/orders&quot;},&quot;methods&quot;:[&quot;GET&quot;],&quot;ignoreUriCase&quot;:false}}}]}]}]</p>
         */
        @NameInMap("items")
        public java.util.List<ApiRouteConflictInfo> items;

        public static DetectHttpApiConflictsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DetectHttpApiConflictsResponseBodyData self = new DetectHttpApiConflictsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DetectHttpApiConflictsResponseBodyData setItems(java.util.List<ApiRouteConflictInfo> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ApiRouteConflictInfo> getItems() {
            return this.items;
        }

    }

}
