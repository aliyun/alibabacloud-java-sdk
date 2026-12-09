// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListConnector2InstanceResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;instanceList&quot;: [
     *     {
     *       &quot;instanceId&quot;: &quot;inst_7127ac2ea3b3xxxxxxxxadfdd9_13673xxx&quot;,
     *       &quot;instanceName&quot;: &quot;test-instance-1772219375&quot;,
     *       &quot;description&quot;: &quot;123&quot;,
     *       &quot;toolkitName&quot;: &quot;yuque&quot;,
     *       &quot;toolkitCode&quot;: &quot;YUQUE&quot;,
     *       &quot;toolkitDescription&quot;: &quot;123&quot;
     *     }
     *   ],
     *   &quot;hasNext&quot;: true,
     *   &quot;maxResults&quot;: 20,
     *   &quot;nextToken&quot;: &quot;4a05405025964b51bf6686230332dc30&quot;
     * }</p>
     */
    @NameInMap("data")
    public ListConnector2InstanceResponseBodyData data;

    /**
     * <p>The message about the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>Requests throttling triggered.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>38F6F720-17DE-58B2-8AA0-B318A3ED8A85</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The status code returned by the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListConnector2InstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListConnector2InstanceResponseBody self = new ListConnector2InstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public ListConnector2InstanceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListConnector2InstanceResponseBody setData(ListConnector2InstanceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListConnector2InstanceResponseBodyData getData() {
        return this.data;
    }

    public ListConnector2InstanceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListConnector2InstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListConnector2InstanceResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListConnector2InstanceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListConnector2InstanceResponseBodyDataInstanceList extends TeaModel {
        /**
         * <p>The description of the connector connection instance.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>inst_7127ac2ea3b3xxxxxxxxadfdd9_13673xxx</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The name of the connection instance.</p>
         * 
         * <strong>example:</strong>
         * <p>test-instance-1772219375</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>app code</p>
         * 
         * <strong>example:</strong>
         * <p>YUQUE</p>
         */
        @NameInMap("toolkitCode")
        public String toolkitCode;

        /**
         * <p>The description of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("toolkitDescription")
        public String toolkitDescription;

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>yuque</p>
         */
        @NameInMap("toolkitName")
        public String toolkitName;

        public static ListConnector2InstanceResponseBodyDataInstanceList build(java.util.Map<String, ?> map) throws Exception {
            ListConnector2InstanceResponseBodyDataInstanceList self = new ListConnector2InstanceResponseBodyDataInstanceList();
            return TeaModel.build(map, self);
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setToolkitCode(String toolkitCode) {
            this.toolkitCode = toolkitCode;
            return this;
        }
        public String getToolkitCode() {
            return this.toolkitCode;
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setToolkitDescription(String toolkitDescription) {
            this.toolkitDescription = toolkitDescription;
            return this;
        }
        public String getToolkitDescription() {
            return this.toolkitDescription;
        }

        public ListConnector2InstanceResponseBodyDataInstanceList setToolkitName(String toolkitName) {
            this.toolkitName = toolkitName;
            return this;
        }
        public String getToolkitName() {
            return this.toolkitName;
        }

    }

    public static class ListConnector2InstanceResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether a next page is available.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        @NameInMap("hasNext")
        public Boolean hasNext;

        /**
         * <p>The list of instances.</p>
         */
        @NameInMap("instanceList")
        public java.util.List<ListConnector2InstanceResponseBodyDataInstanceList> instanceList;

        /**
         * <p>The maximum number of entries to return.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The token used for token-based pagination. Pass this token in a subsequent request to retrieve the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>4a05405025964b51bf6686230332dc30</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        public static ListConnector2InstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListConnector2InstanceResponseBodyData self = new ListConnector2InstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListConnector2InstanceResponseBodyData setHasNext(Boolean hasNext) {
            this.hasNext = hasNext;
            return this;
        }
        public Boolean getHasNext() {
            return this.hasNext;
        }

        public ListConnector2InstanceResponseBodyData setInstanceList(java.util.List<ListConnector2InstanceResponseBodyDataInstanceList> instanceList) {
            this.instanceList = instanceList;
            return this;
        }
        public java.util.List<ListConnector2InstanceResponseBodyDataInstanceList> getInstanceList() {
            return this.instanceList;
        }

        public ListConnector2InstanceResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListConnector2InstanceResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
