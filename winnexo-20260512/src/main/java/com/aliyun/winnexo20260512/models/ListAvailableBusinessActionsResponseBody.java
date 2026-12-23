// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListAvailableBusinessActionsResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the directory query is blocked. For related causes, see diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("blocked")
    public Boolean blocked;

    /**
     * <p>The response status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The list of diagnostic information for the directory query.</p>
     */
    @NameInMap("diagnostics")
    public java.util.List<ListAvailableBusinessActionsResponseBodyDiagnostics> diagnostics;

    /**
     * <p>The list of available business actions on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListAvailableBusinessActionsResponseBodyItems> items;

    /**
     * <p>The response message of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The page number of the returned results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>The number of items per page for the returned results.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The unique identifier of the request, which is used to locate the request.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of business actions that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListAvailableBusinessActionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAvailableBusinessActionsResponseBody self = new ListAvailableBusinessActionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAvailableBusinessActionsResponseBody setBlocked(Boolean blocked) {
        this.blocked = blocked;
        return this;
    }
    public Boolean getBlocked() {
        return this.blocked;
    }

    public ListAvailableBusinessActionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListAvailableBusinessActionsResponseBody setDiagnostics(java.util.List<ListAvailableBusinessActionsResponseBodyDiagnostics> diagnostics) {
        this.diagnostics = diagnostics;
        return this;
    }
    public java.util.List<ListAvailableBusinessActionsResponseBodyDiagnostics> getDiagnostics() {
        return this.diagnostics;
    }

    public ListAvailableBusinessActionsResponseBody setItems(java.util.List<ListAvailableBusinessActionsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListAvailableBusinessActionsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListAvailableBusinessActionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListAvailableBusinessActionsResponseBody setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListAvailableBusinessActionsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAvailableBusinessActionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAvailableBusinessActionsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListAvailableBusinessActionsResponseBodyDiagnostics extends TeaModel {
        /**
         * <p>The handling hint corresponding to the diagnostic reason.</p>
         * 
         * <strong>example:</strong>
         * <p>The business action directory is temporarily unavailable. Try again later</p>
         */
        @NameInMap("hint")
        public String hint;

        /**
         * <p>The diagnostic reason code.</p>
         * 
         * <strong>example:</strong>
         * <p>SOURCE_READ_FAILED</p>
         */
        @NameInMap("reasonCode")
        public String reasonCode;

        public static ListAvailableBusinessActionsResponseBodyDiagnostics build(java.util.Map<String, ?> map) throws Exception {
            ListAvailableBusinessActionsResponseBodyDiagnostics self = new ListAvailableBusinessActionsResponseBodyDiagnostics();
            return TeaModel.build(map, self);
        }

        public ListAvailableBusinessActionsResponseBodyDiagnostics setHint(String hint) {
            this.hint = hint;
            return this;
        }
        public String getHint() {
            return this.hint;
        }

        public ListAvailableBusinessActionsResponseBodyDiagnostics setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

    }

    public static class ListAvailableBusinessActionsResponseBodyItemsTargetRefs extends TeaModel {
        /**
         * <p>The name of the object graph to which the target object type belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("graphName")
        public String graphName;

        /**
         * <p>The name of the target object type.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("objectTypeName")
        public String objectTypeName;

        public static ListAvailableBusinessActionsResponseBodyItemsTargetRefs build(java.util.Map<String, ?> map) throws Exception {
            ListAvailableBusinessActionsResponseBodyItemsTargetRefs self = new ListAvailableBusinessActionsResponseBodyItemsTargetRefs();
            return TeaModel.build(map, self);
        }

        public ListAvailableBusinessActionsResponseBodyItemsTargetRefs setGraphName(String graphName) {
            this.graphName = graphName;
            return this;
        }
        public String getGraphName() {
            return this.graphName;
        }

        public ListAvailableBusinessActionsResponseBodyItemsTargetRefs setObjectTypeName(String objectTypeName) {
            this.objectTypeName = objectTypeName;
            return this;
        }
        public String getObjectTypeName() {
            return this.objectTypeName;
        }

    }

    public static class ListAvailableBusinessActionsResponseBodyItems extends TeaModel {
        /**
         * <p>The business action ID. After the action is selected, it is sent along with the published version and name in the chat message.</p>
         * 
         * <strong>example:</strong>
         * <p>208</p>
         */
        @NameInMap("actionId")
        public String actionId;

        /**
         * <p>The feature description of the business action.</p>
         * 
         * <strong>example:</strong>
         * <p>Modify the follow-up status of a specified customer</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Indicates whether the business action matches the specified digital employees. Matched items are displayed first.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("matched")
        public Boolean matched;

        /**
         * <p>The name of the business action. After the action is selected, it is sent along with the action ID and published version in the chat message.</p>
         * 
         * <strong>example:</strong>
         * <p>Update customer follow-up status</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The list of operation types included in the business action.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;data_modify&quot;, &quot;mcp&quot;]</p>
         */
        @NameInMap("operationKinds")
        public java.util.List<String> operationKinds;

        /**
         * <p>The published version of the business action. After the action is selected, it is sent along with the action ID and name in the chat message.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("publishedVersion")
        public Long publishedVersion;

        /**
         * <p>The matching rank value of the business action.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("rank")
        public Long rank;

        /**
         * <p>The list of target object type references for the business action.</p>
         */
        @NameInMap("targetRefs")
        public java.util.List<ListAvailableBusinessActionsResponseBodyItemsTargetRefs> targetRefs;

        public static ListAvailableBusinessActionsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListAvailableBusinessActionsResponseBodyItems self = new ListAvailableBusinessActionsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListAvailableBusinessActionsResponseBodyItems setActionId(String actionId) {
            this.actionId = actionId;
            return this;
        }
        public String getActionId() {
            return this.actionId;
        }

        public ListAvailableBusinessActionsResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAvailableBusinessActionsResponseBodyItems setMatched(Boolean matched) {
            this.matched = matched;
            return this;
        }
        public Boolean getMatched() {
            return this.matched;
        }

        public ListAvailableBusinessActionsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAvailableBusinessActionsResponseBodyItems setOperationKinds(java.util.List<String> operationKinds) {
            this.operationKinds = operationKinds;
            return this;
        }
        public java.util.List<String> getOperationKinds() {
            return this.operationKinds;
        }

        public ListAvailableBusinessActionsResponseBodyItems setPublishedVersion(Long publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public Long getPublishedVersion() {
            return this.publishedVersion;
        }

        public ListAvailableBusinessActionsResponseBodyItems setRank(Long rank) {
            this.rank = rank;
            return this;
        }
        public Long getRank() {
            return this.rank;
        }

        public ListAvailableBusinessActionsResponseBodyItems setTargetRefs(java.util.List<ListAvailableBusinessActionsResponseBodyItemsTargetRefs> targetRefs) {
            this.targetRefs = targetRefs;
            return this;
        }
        public java.util.List<ListAvailableBusinessActionsResponseBodyItemsTargetRefs> getTargetRefs() {
            return this.targetRefs;
        }

    }

}
