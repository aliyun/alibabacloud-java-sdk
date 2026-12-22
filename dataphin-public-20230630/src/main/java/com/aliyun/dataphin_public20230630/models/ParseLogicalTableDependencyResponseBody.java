// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ParseLogicalTableDependencyResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The parsing result and optional root node of the current working version. This data is not written to the scheduling configuration.</p>
     */
    @NameInMap("Data")
    public ParseLogicalTableDependencyResponseBodyData data;

    /**
     * <p>The HTTP status code of the current request. The business success depends on Success and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request result. If the request fails, use this message together with Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ParseLogicalTableDependencyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ParseLogicalTableDependencyResponseBody self = new ParseLogicalTableDependencyResponseBody();
        return TeaModel.build(map, self);
    }

    public ParseLogicalTableDependencyResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ParseLogicalTableDependencyResponseBody setData(ParseLogicalTableDependencyResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ParseLogicalTableDependencyResponseBodyData getData() {
        return this.data;
    }

    public ParseLogicalTableDependencyResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ParseLogicalTableDependencyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ParseLogicalTableDependencyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ParseLogicalTableDependencyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod extends TeaModel {
        /**
         * <p>The dependency period type of the root node. The value is fixed to CURRENT_PERIOD.</p>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_PERIOD</p>
         */
        @NameInMap("DependencyPeriodType")
        public String dependencyPeriodType;

        /**
         * <p>The period offset of the root node. The root node does not use an offset. You do not need to specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodOffset")
        public Integer periodOffset;

        public static ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod build(java.util.Map<String, ?> map) throws Exception {
            ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod self = new ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod();
            return TeaModel.build(map, self);
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod setDependencyPeriodType(String dependencyPeriodType) {
            this.dependencyPeriodType = dependencyPeriodType;
            return this;
        }
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod setPeriodOffset(Integer periodOffset) {
            this.periodOffset = periodOffset;
            return this;
        }
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

    }

    public static class ParseLogicalTableDependencyResponseBodyDataRootNode extends TeaModel {
        /**
         * <p>Fixed to false. To add a root dependency, place the entire RootNode into the upstream array.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AddManually")
        public Boolean addManually;

        /**
         * <p>Fixed to false. The root node is added by the caller as needed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoParse")
        public Boolean autoParse;

        /**
         * <p>The business type of the root node. The root node is provided by the scheduling system. Retain the returned business type. You do not need to select it.</p>
         * 
         * <strong>example:</strong>
         * <p>SCRIPT</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The dependent fields of the root node. You do not need to specify source fields for the root node. Retain the returned value.</p>
         */
        @NameInMap("DependFields")
        public java.util.List<String> dependFields;

        /**
         * <p>The dependency period of the root node. The root node depends on the current period. Use the returned object directly.</p>
         */
        @NameInMap("DependencyPeriod")
        public ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod dependencyPeriod;

        /**
         * <p>The dependency strategy of the root node. The value is fixed to LAST, which indicates the last instance.</p>
         * 
         * <strong>example:</strong>
         * <p>LAST</p>
         */
        @NameInMap("DependencyStrategy")
        public String dependencyStrategy;

        /**
         * <p>The edge dependency strategy of the root node. The value is fixed to ALL_SUCCESS.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_SUCCESS</p>
         */
        @NameInMap("EdgeDependencyStrategy")
        public String edgeDependencyStrategy;

        /**
         * <p>The affected fields of the root node. When adding a root node, this parameter applies to all non-partition fields of the current table by default.</p>
         */
        @NameInMap("EffectFields")
        public java.util.List<String> effectFields;

        /**
         * <p>The ID of the root node available for the current project. Retain the original value when adding a root node.</p>
         * 
         * <strong>example:</strong>
         * <p>n_8189818084404887553</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The display name of the root node.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The scheduling output name of the root node. Retain the original value when adding a root node.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeOutputName")
        public String nodeOutputName;

        /**
         * <p>The output table name of the root node. The root node does not correspond to a source table. This parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>t_test</p>
         */
        @NameInMap("NodeOutputTableName")
        public String nodeOutputTableName;

        /**
         * <p>The scheduling node type identifier of the root node. Retain the returned value.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCESS</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>Fixed to false. The root node is not the table itself.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SelfDepend")
        public Boolean selfDepend;

        /**
         * <p>True when a root node is returned. The RootNode is empty when no available root node exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Valid")
        public Boolean valid;

        public static ParseLogicalTableDependencyResponseBodyDataRootNode build(java.util.Map<String, ?> map) throws Exception {
            ParseLogicalTableDependencyResponseBodyDataRootNode self = new ParseLogicalTableDependencyResponseBodyDataRootNode();
            return TeaModel.build(map, self);
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setAddManually(Boolean addManually) {
            this.addManually = addManually;
            return this;
        }
        public Boolean getAddManually() {
            return this.addManually;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setAutoParse(Boolean autoParse) {
            this.autoParse = autoParse;
            return this;
        }
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setDependFields(java.util.List<String> dependFields) {
            this.dependFields = dependFields;
            return this;
        }
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setDependencyPeriod(ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod dependencyPeriod) {
            this.dependencyPeriod = dependencyPeriod;
            return this;
        }
        public ParseLogicalTableDependencyResponseBodyDataRootNodeDependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setDependencyStrategy(String dependencyStrategy) {
            this.dependencyStrategy = dependencyStrategy;
            return this;
        }
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setEdgeDependencyStrategy(String edgeDependencyStrategy) {
            this.edgeDependencyStrategy = edgeDependencyStrategy;
            return this;
        }
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setEffectFields(java.util.List<String> effectFields) {
            this.effectFields = effectFields;
            return this;
        }
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setNodeOutputName(String nodeOutputName) {
            this.nodeOutputName = nodeOutputName;
            return this;
        }
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setNodeOutputTableName(String nodeOutputTableName) {
            this.nodeOutputTableName = nodeOutputTableName;
            return this;
        }
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setSelfDepend(Boolean selfDepend) {
            this.selfDepend = selfDepend;
            return this;
        }
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        public ParseLogicalTableDependencyResponseBodyDataRootNode setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

    public static class ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod extends TeaModel {
        /**
         * <p>The time range of the dependency. Valid values:</p>
         * <ul>
         * <li>CURRENT_PERIOD: current day.</li>
         * <li>LAST_PERIOD: previous day.</li>
         * <li>LAST_N_PERIOD: previous N days.</li>
         * <li>LAST_24_HOUR: 24 hours before the scheduled run.
         * Save the configuration based on the returned value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_PERIOD</p>
         */
        @NameInMap("DependencyPeriodType")
        public String dependencyPeriodType;

        /**
         * <p>The number of days to offset backward. This parameter is only used when DependencyPeriodType is set to LAST_N_PERIOD.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodOffset")
        public Integer periodOffset;

        public static ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod build(java.util.Map<String, ?> map) throws Exception {
            ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod self = new ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod();
            return TeaModel.build(map, self);
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod setDependencyPeriodType(String dependencyPeriodType) {
            this.dependencyPeriodType = dependencyPeriodType;
            return this;
        }
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod setPeriodOffset(Integer periodOffset) {
            this.periodOffset = periodOffset;
            return this;
        }
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

    }

    public static class ParseLogicalTableDependencyResponseBodyDataUpstreamNodes extends TeaModel {
        /**
         * <p>Indicates whether you need to manually add the output task. If this parameter is set to true and NodeId is missing, retain the source table name and verify the upstream node. This parameter can be omitted when manually associating a node by a known NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AddManually")
        public Boolean addManually;

        /**
         * <p>Indicates whether the dependency is obtained from automatic parsing. Retain the original value when reusing the result. This parameter can be omitted when manually specifying NodeId, and the default value is false. If NodeId is not specified, the default value is true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoParse")
        public Boolean autoParse;

        /**
         * <p>The business type of the node. Valid values:</p>
         * <ul>
         * <li>SCRIPT: script node.</li>
         * <li>LOGICAL_TABLE: logical table node.
         * This parameter can be omitted when you manually specify NodeId. If you specify this parameter, the value must match the actual type of the node.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LOGICAL_TABLE</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The array of upstream field names that the current node depends on. This parameter can be an empty array if the dependency is only on the table. When you specify this parameter, the field names cannot be blank.</p>
         */
        @NameInMap("DependFields")
        public java.util.List<String> dependFields;

        /**
         * <p>The scheduling period of the upstream instance that the current node depends on. If this parameter is omitted, the value is populated based on the scheduling configuration. If you specify this parameter, you must specify DependencyPeriodType. A manual self-dependency cannot point to the current period.</p>
         */
        @NameInMap("DependencyPeriod")
        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod dependencyPeriod;

        /**
         * <p>The instance selection strategy for automatic parsing. Valid values:</p>
         * <ul>
         * <li>ALL: all instances.</li>
         * <li>FIRST: first instance.</li>
         * <li>LAST: last instance.</li>
         * <li>NEAR: nearest instance that is not earlier than the downstream instance.</li>
         * <li>NEAR_LAST: nearest instance that is not later than the downstream instance.
         * Retain the returned value when saving.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LAST</p>
         */
        @NameInMap("DependencyStrategy")
        public String dependencyStrategy;

        /**
         * <p>The edge dependency strategy. By default, ALL_SUCCESS is returned when automatic parsing matches a node. This parameter can be empty if no scheduling configuration is parsed.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_SUCCESS</p>
         */
        @NameInMap("EdgeDependencyStrategy")
        public String edgeDependencyStrategy;

        /**
         * <p>The array of current table field names affected by this dependency. If this parameter is omitted when manually adding a dependency, all non-partition fields of the current table are affected. The array elements cannot be blank strings.</p>
         */
        @NameInMap("EffectFields")
        public java.util.List<String> effectFields;

        /**
         * <p>The string ID of the scheduling node. Specify this parameter when manually adding an upstream node. You can use the parsing result or RootNode.NodeId. This parameter can be empty if the output node cannot be parsed. In this case, you must set AddManually to true and specify a non-empty NodeOutputTableName.</p>
         * 
         * <strong>example:</strong>
         * <p>n_8643256061233201154</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The name of the scheduling node, which is used for display and dependency troubleshooting. This parameter can be omitted for manual entry. Do not use the node name instead of NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The scheduling output name of the node. Retain this value when reusing the parsing result. This parameter can be omitted when manually associating a node by NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>ld_odps_vvp.fct_c21c3ac0af</p>
         */
        @NameInMap("NodeOutputName")
        public String nodeOutputName;

        /**
         * <p>The name of the table generated by the node. For a logical table node, this parameter must specify a single table in the format of Database name.Table name. Do not concatenate multiple tables with commas. This parameter is required if the node ID is not parsed.</p>
         * 
         * <strong>example:</strong>
         * <p>ld_odps_vvp.fct_c21c3ac0af</p>
         */
        @NameInMap("NodeOutputTableName")
        public String nodeOutputTableName;

        /**
         * <p>The node type identifier provided by the scheduling system, which varies based on the specific task type. When manually associating a node, you only need to pass NodeId. You do not need to specify the type.</p>
         * 
         * <strong>example:</strong>
         * <p>BBOX_LOGIC_TABLE_NODE</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>Indicates whether the node depends on the current table itself. If you manually set this parameter to true, NodeId must be the output node of the current table, and CURRENT_PERIOD cannot be used. This parameter can be omitted for common external dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SelfDepend")
        public Boolean selfDepend;

        /**
         * <p>Indicates whether the dependency is valid. If this parameter is omitted during saving, the default value is true. If the parsing result is false, check the node first. You cannot fix a missing upstream dependency by only modifying this flag.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Valid")
        public Boolean valid;

        public static ParseLogicalTableDependencyResponseBodyDataUpstreamNodes build(java.util.Map<String, ?> map) throws Exception {
            ParseLogicalTableDependencyResponseBodyDataUpstreamNodes self = new ParseLogicalTableDependencyResponseBodyDataUpstreamNodes();
            return TeaModel.build(map, self);
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setAddManually(Boolean addManually) {
            this.addManually = addManually;
            return this;
        }
        public Boolean getAddManually() {
            return this.addManually;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setAutoParse(Boolean autoParse) {
            this.autoParse = autoParse;
            return this;
        }
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setDependFields(java.util.List<String> dependFields) {
            this.dependFields = dependFields;
            return this;
        }
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setDependencyPeriod(ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod dependencyPeriod) {
            this.dependencyPeriod = dependencyPeriod;
            return this;
        }
        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodesDependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setDependencyStrategy(String dependencyStrategy) {
            this.dependencyStrategy = dependencyStrategy;
            return this;
        }
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setEdgeDependencyStrategy(String edgeDependencyStrategy) {
            this.edgeDependencyStrategy = edgeDependencyStrategy;
            return this;
        }
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setEffectFields(java.util.List<String> effectFields) {
            this.effectFields = effectFields;
            return this;
        }
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setNodeOutputName(String nodeOutputName) {
            this.nodeOutputName = nodeOutputName;
            return this;
        }
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setNodeOutputTableName(String nodeOutputTableName) {
            this.nodeOutputTableName = nodeOutputTableName;
            return this;
        }
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setSelfDepend(Boolean selfDepend) {
            this.selfDepend = selfDepend;
            return this;
        }
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        public ParseLogicalTableDependencyResponseBodyDataUpstreamNodes setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

    public static class ParseLogicalTableDependencyResponseBodyData extends TeaModel {
        /**
         * <p>The root node object of the current project. This parameter can be empty. If you need to add a root node, place this object in an array and pass it to Command.Schedule.UpstreamNodes. Do not pass a single object directly.</p>
         */
        @NameInMap("RootNode")
        public ParseLogicalTableDependencyResponseBodyDataRootNode rootNode;

        /**
         * <p>The array of upstream dependencies obtained from parsing. The root node is not automatically added. After confirmation, pass the entire array to Command.Schedule.UpstreamNodes. Passing an empty array directly clears existing dependencies.</p>
         */
        @NameInMap("UpstreamNodes")
        public java.util.List<ParseLogicalTableDependencyResponseBodyDataUpstreamNodes> upstreamNodes;

        public static ParseLogicalTableDependencyResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ParseLogicalTableDependencyResponseBodyData self = new ParseLogicalTableDependencyResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ParseLogicalTableDependencyResponseBodyData setRootNode(ParseLogicalTableDependencyResponseBodyDataRootNode rootNode) {
            this.rootNode = rootNode;
            return this;
        }
        public ParseLogicalTableDependencyResponseBodyDataRootNode getRootNode() {
            return this.rootNode;
        }

        public ParseLogicalTableDependencyResponseBodyData setUpstreamNodes(java.util.List<ParseLogicalTableDependencyResponseBodyDataUpstreamNodes> upstreamNodes) {
            this.upstreamNodes = upstreamNodes;
            return this;
        }
        public java.util.List<ParseLogicalTableDependencyResponseBodyDataUpstreamNodes> getUpstreamNodes() {
            return this.upstreamNodes;
        }

    }

}
