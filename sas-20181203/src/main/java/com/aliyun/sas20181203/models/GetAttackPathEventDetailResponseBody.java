// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackPathEventDetailResponseBody extends TeaModel {
    /**
     * <p>The attack path event details.</p>
     */
    @NameInMap("AttackPathEvent")
    public GetAttackPathEventDetailResponseBodyAttackPathEvent attackPathEvent;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7BC55C8F-226E-5AF5-9A2C-2EC43864****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAttackPathEventDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAttackPathEventDetailResponseBody self = new GetAttackPathEventDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAttackPathEventDetailResponseBody setAttackPathEvent(GetAttackPathEventDetailResponseBodyAttackPathEvent attackPathEvent) {
        this.attackPathEvent = attackPathEvent;
        return this;
    }
    public GetAttackPathEventDetailResponseBodyAttackPathEvent getAttackPathEvent() {
        return this.attackPathEvent;
    }

    public GetAttackPathEventDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset extends TeaModel {
        /**
         * <p>The subtype of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18ifsr1tu1dx39****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>db-server-01</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The region ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Non-sensitive asset.</li>
         * <li><strong>1</strong>: Sensitive asset.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SensitiveAssetFlag")
        public Integer sensitiveAssetFlag;

        /**
         * <p>The vendor of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset build(java.util.Map<String, ?> map) throws Exception {
            GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset self = new GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset();
            return TeaModel.build(map, self);
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setSensitiveAssetFlag(Integer sensitiveAssetFlag) {
            this.sensitiveAssetFlag = sensitiveAssetFlag;
            return this;
        }
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList extends TeaModel {
        /**
         * <p>The edge ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("EdgeId")
        public Long edgeId;

        /**
         * <p>The edge type.</p>
         * 
         * <strong>example:</strong>
         * <p>role_trust_user</p>
         */
        @NameInMap("EdgeType")
        public String edgeType;

        /**
         * <p>The element type of the edge.</p>
         * 
         * <strong>example:</strong>
         * <p>branch</p>
         */
        @NameInMap("ElementType")
        public String elementType;

        /**
         * <p>The UUID of the end node of the edge.</p>
         * 
         * <strong>example:</strong>
         * <p>52d59cca9d1768bab5fe081317637990</p>
         */
        @NameInMap("EndNodeUuid")
        public String endNodeUuid;

        /**
         * <p>The description of the repair suggestion.</p>
         * 
         * <strong>example:</strong>
         * <p>The RAM role is granted the administrator permissions and trusts the user of another Alibaba Cloud account. In this case, the current Alibaba Cloud account may be fully controlled by the trusted Alibaba Cloud account. We recommend that you delete the trust relationship. If you need to trust another Alibaba Cloud account, we recommend that you split your business requirements and follow the principle of least privilege to grant permissions across accounts in a fine-grained manner. You can also use RAM.\n\nIf you confirm that the role does not need to trust an Alibaba Cloud account, perform the following operations: In the RAM console, click the required RAM role. On the page that appears, view the trust policy of the role. Then, edit the Service field to delete the trust relationship. If you confirm that permissions can be reduced, perform the following operations: In the RAM console, click the required RAM role. On the page that appears, view the permissions of the role. Then, find the policy that defines the administrator permissions and revoke the policy. Attach another policy to the role based on your business requirements.</p>
         */
        @NameInMap("RepairSuggestionDisplay")
        public String repairSuggestionDisplay;

        /**
         * <p>The UUID of the start node of the edge.</p>
         * 
         * <strong>example:</strong>
         * <p>b7e1bd42c4ca47f69020f4a27b47d2b4</p>
         */
        @NameInMap("StartNodeUuid")
        public String startNodeUuid;

        public static GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList build(java.util.Map<String, ?> map) throws Exception {
            GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList self = new GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList();
            return TeaModel.build(map, self);
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setEdgeId(Long edgeId) {
            this.edgeId = edgeId;
            return this;
        }
        public Long getEdgeId() {
            return this.edgeId;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setEdgeType(String edgeType) {
            this.edgeType = edgeType;
            return this;
        }
        public String getEdgeType() {
            return this.edgeType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setElementType(String elementType) {
            this.elementType = elementType;
            return this;
        }
        public String getElementType() {
            return this.elementType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setEndNodeUuid(String endNodeUuid) {
            this.endNodeUuid = endNodeUuid;
            return this;
        }
        public String getEndNodeUuid() {
            return this.endNodeUuid;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setRepairSuggestionDisplay(String repairSuggestionDisplay) {
            this.repairSuggestionDisplay = repairSuggestionDisplay;
            return this;
        }
        public String getRepairSuggestionDisplay() {
            return this.repairSuggestionDisplay;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList setStartNodeUuid(String startNodeUuid) {
            this.startNodeUuid = startNodeUuid;
            return this;
        }
        public String getStartNodeUuid() {
            return this.startNodeUuid;
        }

    }

    public static class GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList extends TeaModel {
        /**
         * <p>Indicates whether the asset is an AI asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Non-AI asset.</li>
         * <li><strong>1</strong>: AI asset.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AiAssetFlag")
        public Integer aiAssetFlag;

        /**
         * <p>The element type of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>branch</p>
         */
        @NameInMap("ElementType")
        public String elementType;

        /**
         * <p>The node details.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;assetId&quot;:0}</p>
         */
        @NameInMap("NodeDetail")
        public String nodeDetail;

        /**
         * <p>The node name.</p>
         * 
         * <strong>example:</strong>
         * <p>hypermatch_uploader</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The node type.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>The node UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>52d59cca9d1768bab5fe081317637990</p>
         */
        @NameInMap("NodeUuid")
        public String nodeUuid;

        /**
         * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Non-sensitive asset.</li>
         * <li><strong>1</strong>: Sensitive asset.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SensitiveAssetFlag")
        public Integer sensitiveAssetFlag;

        public static GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList build(java.util.Map<String, ?> map) throws Exception {
            GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList self = new GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList();
            return TeaModel.build(map, self);
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setAiAssetFlag(Integer aiAssetFlag) {
            this.aiAssetFlag = aiAssetFlag;
            return this;
        }
        public Integer getAiAssetFlag() {
            return this.aiAssetFlag;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setElementType(String elementType) {
            this.elementType = elementType;
            return this;
        }
        public String getElementType() {
            return this.elementType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setNodeDetail(String nodeDetail) {
            this.nodeDetail = nodeDetail;
            return this;
        }
        public String getNodeDetail() {
            return this.nodeDetail;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setNodeUuid(String nodeUuid) {
            this.nodeUuid = nodeUuid;
            return this;
        }
        public String getNodeUuid() {
            return this.nodeUuid;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList setSensitiveAssetFlag(Integer sensitiveAssetFlag) {
            this.sensitiveAssetFlag = sensitiveAssetFlag;
            return this;
        }
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

    }

    public static class GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset extends TeaModel {
        /**
         * <p>The subtype of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>14</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-25b24****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>web-server-01</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The region ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>Indicates whether the asset is a sensitive asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Non-sensitive asset.</li>
         * <li><strong>1</strong>: Sensitive asset.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SensitiveAssetFlag")
        public Integer sensitiveAssetFlag;

        /**
         * <p>The vendor of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset build(java.util.Map<String, ?> map) throws Exception {
            GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset self = new GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset();
            return TeaModel.build(map, self);
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setSensitiveAssetFlag(Integer sensitiveAssetFlag) {
            this.sensitiveAssetFlag = sensitiveAssetFlag;
            return this;
        }
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class GetAttackPathEventDetailResponseBodyAttackPathEvent extends TeaModel {
        /**
         * <p>The destination asset.</p>
         */
        @NameInMap("DstAsset")
        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset dstAsset;

        /**
         * <p>The timestamp when the event first occurred. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735956726000</p>
         */
        @NameInMap("FirstTime")
        public Long firstTime;

        /**
         * <p>The timestamp when the event was last detected. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1741832168000</p>
         */
        @NameInMap("LastTime")
        public Long lastTime;

        /**
         * <p>The description of the path details.</p>
         * 
         * <strong>example:</strong>
         * <p>The system detects that the role that trusts another Alibaba Cloud account has administrator permissions. This can cause the system to be fully controlled. We recommend that you delete the trust relationship and review the permissions of the role.</p>
         */
        @NameInMap("PathDetailDesc")
        public String pathDetailDesc;

        /**
         * <p>The list of path event edges.</p>
         */
        @NameInMap("PathEventEdgeList")
        public java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList> pathEventEdgeList;

        /**
         * <p>The list of path nodes.</p>
         */
        @NameInMap("PathEventNodeList")
        public java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList> pathEventNodeList;

        /**
         * <p>The generation status of the attack path interpretation result.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("PathInterpretationStatus")
        public String pathInterpretationStatus;

        /**
         * <p>The URL to access the attack path interpretation result.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/attack-path/interpretation.html">https://example.com/attack-path/interpretation.html</a></p>
         */
        @NameInMap("PathInterpretationUrl")
        public String pathInterpretationUrl;

        /**
         * <p>The path name.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs_get_credential_by_create_login_profile</p>
         */
        @NameInMap("PathName")
        public String pathName;

        /**
         * <p>The description of the path name.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS Instance Can Obtain Long-term Access Credential by Enabling Console Logon for RAM User</p>
         */
        @NameInMap("PathNameDesc")
        public String pathNameDesc;

        /**
         * <p>The path type.</p>
         * 
         * <strong>example:</strong>
         * <p>role_escalation</p>
         */
        @NameInMap("PathType")
        public String pathType;

        /**
         * <p>The description of the path type.</p>
         * 
         * <strong>example:</strong>
         * <p>Privilege Escalation by Role</p>
         */
        @NameInMap("PathTypeDesc")
        public String pathTypeDesc;

        /**
         * <p>The risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>suspicious</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        /**
         * <p>The source asset.</p>
         */
        @NameInMap("SrcAsset")
        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset srcAsset;

        public static GetAttackPathEventDetailResponseBodyAttackPathEvent build(java.util.Map<String, ?> map) throws Exception {
            GetAttackPathEventDetailResponseBodyAttackPathEvent self = new GetAttackPathEventDetailResponseBodyAttackPathEvent();
            return TeaModel.build(map, self);
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setDstAsset(GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset dstAsset) {
            this.dstAsset = dstAsset;
            return this;
        }
        public GetAttackPathEventDetailResponseBodyAttackPathEventDstAsset getDstAsset() {
            return this.dstAsset;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setFirstTime(Long firstTime) {
            this.firstTime = firstTime;
            return this;
        }
        public Long getFirstTime() {
            return this.firstTime;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setLastTime(Long lastTime) {
            this.lastTime = lastTime;
            return this;
        }
        public Long getLastTime() {
            return this.lastTime;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathDetailDesc(String pathDetailDesc) {
            this.pathDetailDesc = pathDetailDesc;
            return this;
        }
        public String getPathDetailDesc() {
            return this.pathDetailDesc;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathEventEdgeList(java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList> pathEventEdgeList) {
            this.pathEventEdgeList = pathEventEdgeList;
            return this;
        }
        public java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventEdgeList> getPathEventEdgeList() {
            return this.pathEventEdgeList;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathEventNodeList(java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList> pathEventNodeList) {
            this.pathEventNodeList = pathEventNodeList;
            return this;
        }
        public java.util.List<GetAttackPathEventDetailResponseBodyAttackPathEventPathEventNodeList> getPathEventNodeList() {
            return this.pathEventNodeList;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathInterpretationStatus(String pathInterpretationStatus) {
            this.pathInterpretationStatus = pathInterpretationStatus;
            return this;
        }
        public String getPathInterpretationStatus() {
            return this.pathInterpretationStatus;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathInterpretationUrl(String pathInterpretationUrl) {
            this.pathInterpretationUrl = pathInterpretationUrl;
            return this;
        }
        public String getPathInterpretationUrl() {
            return this.pathInterpretationUrl;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathName(String pathName) {
            this.pathName = pathName;
            return this;
        }
        public String getPathName() {
            return this.pathName;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathNameDesc(String pathNameDesc) {
            this.pathNameDesc = pathNameDesc;
            return this;
        }
        public String getPathNameDesc() {
            return this.pathNameDesc;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathType(String pathType) {
            this.pathType = pathType;
            return this;
        }
        public String getPathType() {
            return this.pathType;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setPathTypeDesc(String pathTypeDesc) {
            this.pathTypeDesc = pathTypeDesc;
            return this;
        }
        public String getPathTypeDesc() {
            return this.pathTypeDesc;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public GetAttackPathEventDetailResponseBodyAttackPathEvent setSrcAsset(GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset srcAsset) {
            this.srcAsset = srcAsset;
            return this;
        }
        public GetAttackPathEventDetailResponseBodyAttackPathEventSrcAsset getSrcAsset() {
            return this.srcAsset;
        }

    }

}
