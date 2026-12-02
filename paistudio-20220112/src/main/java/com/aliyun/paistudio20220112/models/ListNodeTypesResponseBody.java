// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListNodeTypesResponseBody extends TeaModel {
    /**
     * <p>The collection of resource hypernode specifications.</p>
     */
    @NameInMap("HyperNodeTypes")
    public java.util.List<NodeType> hyperNodeTypes;

    /**
     * <p>The collection of resource node specifications.</p>
     */
    @NameInMap("NodeTypes")
    public java.util.List<NodeType> nodeTypes;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The node statistics information for the specification under the specified filter conditions.</p>
     */
    @NameInMap("Statistics")
    public java.util.List<NodeTypeStatistic> statistics;

    public static ListNodeTypesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListNodeTypesResponseBody self = new ListNodeTypesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListNodeTypesResponseBody setHyperNodeTypes(java.util.List<NodeType> hyperNodeTypes) {
        this.hyperNodeTypes = hyperNodeTypes;
        return this;
    }
    public java.util.List<NodeType> getHyperNodeTypes() {
        return this.hyperNodeTypes;
    }

    public ListNodeTypesResponseBody setNodeTypes(java.util.List<NodeType> nodeTypes) {
        this.nodeTypes = nodeTypes;
        return this;
    }
    public java.util.List<NodeType> getNodeTypes() {
        return this.nodeTypes;
    }

    public ListNodeTypesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListNodeTypesResponseBody setStatistics(java.util.List<NodeTypeStatistic> statistics) {
        this.statistics = statistics;
        return this;
    }
    public java.util.List<NodeTypeStatistic> getStatistics() {
        return this.statistics;
    }

}
