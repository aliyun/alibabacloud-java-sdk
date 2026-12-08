// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ListAINodePoolsResponseBody extends TeaModel {
    /**
     * <p>The details of the AI node resource pools.</p>
     */
    @NameInMap("AINodePoolInfos")
    public java.util.List<ListAINodePoolsResponseBodyAINodePoolInfos> AINodePoolInfos;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAINodePoolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAINodePoolsResponseBody self = new ListAINodePoolsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAINodePoolsResponseBody setAINodePoolInfos(java.util.List<ListAINodePoolsResponseBodyAINodePoolInfos> AINodePoolInfos) {
        this.AINodePoolInfos = AINodePoolInfos;
        return this;
    }
    public java.util.List<ListAINodePoolsResponseBodyAINodePoolInfos> getAINodePoolInfos() {
        return this.AINodePoolInfos;
    }

    public ListAINodePoolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos extends TeaModel {
        /**
         * <p>The type of the object to which the AI node is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>model_serving</p>
         */
        @NameInMap("BindObject")
        public String bindObject;

        /**
         * <p>The status of the AI node. Valid values:</p>
         * <ul>
         * <li>unbound: The AI node is not bound.</li>
         * <li>bound: The AI node is bound.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>bound：表示已绑定。</p>
         */
        @NameInMap("BindStatus")
        public String bindStatus;

        /**
         * <p>The time when the AI node was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-10-09T02:07:15Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>adbpg-ainode</p>
         */
        @NameInMap("Namespace")
        public String namespace;

        /**
         * <p>The name of the AI node.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-xxxxxxxxx</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The node specifications of the AI node. The following specifications are supported:</p>
         * <pre><code>ADB.AIMedium.1
         * ADB.AILarge.1
         * ADB.AIStandard.2
         * ADB.AIMedium.2
         * ADB.AILarge.2
         * ADB.AIXLarge.2
         * ADB.AIStandard.6
         * ADB.AIMedium.6
         * ADB.AILarge.6
         * ADB.AIXLarge.6
         * ADB.AIStandard.3
         * ADB.AIMedium.3
         * ADB.AILarge.3
         * ADB.AIXLarge.3
         * ADB.AIStandard.4
         * ADB.AIMedium.4
         * ADB.AILarge.4
         * ADB.AIXLarge.4
         * ADB.AIStandard.5
         * ADB.AIMedium.5
         * ADB.AILarge.5
         * ADB.AIXLarge.5
         * ADB.AIStandard.8
         * ADB.AIMedium.8
         * ADB.AILarge.8
         * ADB.AIXLarge.8
         * ADB.AI2XLarge.8
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>ADB.AIStandard.1</p>
         */
        @NameInMap("NodeSpec")
        public String nodeSpec;

        /**
         * <p>The time when the AI node was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-06-16T02:04:42Z</p>
         */
        @NameInMap("UpdateTime")
        public String updateTime;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-j</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos build(java.util.Map<String, ?> map) throws Exception {
            ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos self = new ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos();
            return TeaModel.build(map, self);
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setBindObject(String bindObject) {
            this.bindObject = bindObject;
            return this;
        }
        public String getBindObject() {
            return this.bindObject;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setBindStatus(String bindStatus) {
            this.bindStatus = bindStatus;
            return this;
        }
        public String getBindStatus() {
            return this.bindStatus;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setNodeSpec(String nodeSpec) {
            this.nodeSpec = nodeSpec;
            return this;
        }
        public String getNodeSpec() {
            return this.nodeSpec;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class ListAINodePoolsResponseBodyAINodePoolInfos extends TeaModel {
        /**
         * <p>The detailed information about the AI nodes.</p>
         */
        @NameInMap("AINodeInfos")
        public java.util.List<ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos> AINodeInfos;

        /**
         * <p>The ID of the resource pool to which the AI node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>aipool-xxxxxxxxx</p>
         */
        @NameInMap("AINodePoolId")
        public String AINodePoolId;

        /**
         * <p>The number of nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("NodeNum")
        public String nodeNum;

        public static ListAINodePoolsResponseBodyAINodePoolInfos build(java.util.Map<String, ?> map) throws Exception {
            ListAINodePoolsResponseBodyAINodePoolInfos self = new ListAINodePoolsResponseBodyAINodePoolInfos();
            return TeaModel.build(map, self);
        }

        public ListAINodePoolsResponseBodyAINodePoolInfos setAINodeInfos(java.util.List<ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos> AINodeInfos) {
            this.AINodeInfos = AINodeInfos;
            return this;
        }
        public java.util.List<ListAINodePoolsResponseBodyAINodePoolInfosAINodeInfos> getAINodeInfos() {
            return this.AINodeInfos;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfos setAINodePoolId(String AINodePoolId) {
            this.AINodePoolId = AINodePoolId;
            return this;
        }
        public String getAINodePoolId() {
            return this.AINodePoolId;
        }

        public ListAINodePoolsResponseBodyAINodePoolInfos setNodeNum(String nodeNum) {
            this.nodeNum = nodeNum;
            return this;
        }
        public String getNodeNum() {
            return this.nodeNum;
        }

    }

}
