// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class GetInstanceFeatureGateResponseBody extends TeaModel {
    /**
     * <p>AccessDeniedDetail</p>
     * 
     * <strong>example:</strong>
     * <p>{     &quot;PolicyType&quot;: &quot;AccountLevelIdentityBasedPolicy&quot;,     &quot;AuthPrincipalOwnerId&quot;: &quot;xxx&quot;,     &quot;EncodedDiagnosticMessage&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalType&quot;: &quot;xxx&quot;,     &quot;AuthPrincipalDisplayName&quot;: &quot;xxx&quot;,     &quot;NoPermissionType&quot;: &quot;ImplicitDeny&quot;,     &quot;AuthAction&quot;: &quot;sr:xxx&quot;   }</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GetInstanceFeatureGateResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParams</p>
     */
    @NameInMap("ErrCode")
    public String errCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>Invalid params: [instance not exists].</p>
     */
    @NameInMap("ErrMessage")
    public String errMessage;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>B67D142D-D54E-184F-A306-22BDC01B2XXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of instances.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Total")
    public Integer total;

    public static GetInstanceFeatureGateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInstanceFeatureGateResponseBody self = new GetInstanceFeatureGateResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInstanceFeatureGateResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public GetInstanceFeatureGateResponseBody setData(GetInstanceFeatureGateResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetInstanceFeatureGateResponseBodyData getData() {
        return this.data;
    }

    public GetInstanceFeatureGateResponseBody setErrCode(String errCode) {
        this.errCode = errCode;
        return this;
    }
    public String getErrCode() {
        return this.errCode;
    }

    public GetInstanceFeatureGateResponseBody setErrMessage(String errMessage) {
        this.errMessage = errMessage;
        return this;
    }
    public String getErrMessage() {
        return this.errMessage;
    }

    public GetInstanceFeatureGateResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetInstanceFeatureGateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetInstanceFeatureGateResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetInstanceFeatureGateResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets extends TeaModel {
        /**
         * <p>The name of the data storage volume in the volume set.</p>
         * 
         * <strong>example:</strong>
         * <p>example_data_volume</p>
         */
        @NameInMap("dataVolume")
        public String dataVolume;

        /**
         * <p>The ID of the reserved volume set.</p>
         * 
         * <strong>example:</strong>
         * <p>example-volume-set</p>
         */
        @NameInMap("setId")
        public String setId;

        /**
         * <p>The name of the write-ahead log storage volume in the volume set.</p>
         * 
         * <strong>example:</strong>
         * <p>example_wal_volume</p>
         */
        @NameInMap("walVolume")
        public String walVolume;

        /**
         * <p>The name of the compute group associated with the volume set.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics</p>
         */
        @NameInMap("warehouseName")
        public String warehouseName;

        public static GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets self = new GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets();
            return TeaModel.build(map, self);
        }

        public GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets setDataVolume(String dataVolume) {
            this.dataVolume = dataVolume;
            return this;
        }
        public String getDataVolume() {
            return this.dataVolume;
        }

        public GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets setSetId(String setId) {
            this.setId = setId;
            return this;
        }
        public String getSetId() {
            return this.setId;
        }

        public GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets setWalVolume(String walVolume) {
            this.walVolume = walVolume;
            return this;
        }
        public String getWalVolume() {
            return this.walVolume;
        }

        public GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets setWarehouseName(String warehouseName) {
            this.warehouseName = warehouseName;
            return this;
        }
        public String getWarehouseName() {
            return this.warehouseName;
        }

    }

    public static class GetInstanceFeatureGateResponseBodyData extends TeaModel {
        /**
         * <p>Specifies whether controlling the restart process from the console is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ConsoleControlRestart")
        public Boolean consoleControlRestart;

        /**
         * <p>Specifies whether managing materialized views is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableManageMv")
        public Boolean enableManageMv;

        /**
         * <p>Specifies whether fully managed security groups are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FullManagedSecurityGroup")
        public Boolean fullManagedSecurityGroup;

        /**
         * <p>Specifies whether mounting DLF meta tokens is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("MountDlfMetaToken")
        public Boolean mountDlfMetaToken;

        /**
         * <p>The list of added configuration types.</p>
         */
        @NameInMap("SupportAddConfigTypes")
        public java.util.List<String> supportAddConfigTypes;

        /**
         * <p>Specifies whether data backup is supported. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Data backup is supported.</li>
         * <li><strong>2</strong>: Data backup is not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportBackup")
        public Boolean supportBackup;

        /**
         * <p>Specifies whether instances with free compute resources can be converted to pay-as-you-go instances. A value of true indicates that the conversion is supported. A value of false indicates that the conversion is not supported.</p>
         */
        @NameInMap("SupportConvertComputeFreeToPostPaid")
        public Boolean supportConvertComputeFreeToPostPaid;

        /**
         * <p>Specifies whether creating agents is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportCreateAgent")
        public Boolean supportCreateAgent;

        /**
         * <p>Specifies whether creating compute groups of instance types other than standard is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportCreateNonStandardNodeGroup")
        public Boolean supportCreateNonStandardNodeGroup;

        /**
         * <p>Specifies whether elastic ephemeral disks are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportEed")
        public Boolean supportEed;

        /**
         * <p>Specifies whether AI functions are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportEnableAi")
        public Boolean supportEnableAi;

        /**
         * <p>Specifies whether enabling SSL is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportEnableSSL")
        public Boolean supportEnableSSL;

        /**
         * <p>Specifies whether fast restart is supported during configuration changes.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportFastModeModifyConfig")
        public Boolean supportFastModeModifyConfig;

        /**
         * <p>Specifies whether modifying resources by using fast restart is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportFastModeModifyResource")
        public Boolean supportFastModeModifyResource;

        /**
         * <p>Specifies whether fast restart is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportFastRestart")
        public Boolean supportFastRestart;

        /**
         * <p>Specifies whether FE gateways are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportFeGateway")
        public Boolean supportFeGateway;

        /**
         * <p>Specifies whether custom domain names are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportHostAlias")
        public Boolean supportHostAlias;

        /**
         * <p>Specifies whether modifying the time zone is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportModifyTimezone")
        public Boolean supportModifyTimezone;

        /**
         * <p>Specifies whether deploying Observers across multiple zones is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SupportMultiAZ")
        public Boolean supportMultiAZ;

        /**
         * <p>Specifies whether using compute nodes is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("UseComputeNode")
        public Boolean useComputeNode;

        /**
         * <p>The reason code for why KV compute groups cannot be created. This parameter is empty if KV compute groups are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>UNSUPPORTED_VERSION</p>
         */
        @NameInMap("kvComputeGroupUnavailableReason")
        public String kvComputeGroupUnavailableReason;

        /**
         * <p>The list of reserved managed KV volume sets. This list is not returned in the current version.</p>
         */
        @NameInMap("managedKvVolumeSets")
        public java.util.List<GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets> managedKvVolumeSets;

        /**
         * <p>The reason code for why multimodal compute groups cannot be created. This parameter is empty if multimodal compute groups are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>UNSUPPORTED_VERSION</p>
         */
        @NameInMap("multimodalComputeGroupUnavailableReason")
        public String multimodalComputeGroupUnavailableReason;

        /**
         * <p>Specifies whether Compaction Service is supported.</p>
         */
        @NameInMap("supportCompactionService")
        public Boolean supportCompactionService;

        /**
         * <p>Specifies whether the Compaction Service whitelist feature is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("supportCompactionServiceWhiteList")
        public Boolean supportCompactionServiceWhiteList;

        /**
         * <p>Specifies whether the current instance supports creating KV compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("supportKvComputeGroup")
        public Boolean supportKvComputeGroup;

        /**
         * <p>Specifies whether load-based auto scaling rules are supported.</p>
         */
        @NameInMap("supportLoadBasedAutoScaling")
        public Boolean supportLoadBasedAutoScaling;

        /**
         * <p>Specifies whether the current instance supports creating multimodal compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("supportMultimodalComputeGroup")
        public Boolean supportMultimodalComputeGroup;

        /**
         * <p>Specifies whether the software version of the current instance supports configuring separate data disks and write-ahead log disks for KV compute groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("supportSplitKvDisks")
        public Boolean supportSplitKvDisks;

        /**
         * <p>The types of compute groups that can be created in the current DPI engine version.</p>
         */
        @NameInMap("supportedWarehouseTypes")
        public java.util.List<String> supportedWarehouseTypes;

        public static GetInstanceFeatureGateResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInstanceFeatureGateResponseBodyData self = new GetInstanceFeatureGateResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInstanceFeatureGateResponseBodyData setConsoleControlRestart(Boolean consoleControlRestart) {
            this.consoleControlRestart = consoleControlRestart;
            return this;
        }
        public Boolean getConsoleControlRestart() {
            return this.consoleControlRestart;
        }

        public GetInstanceFeatureGateResponseBodyData setEnableManageMv(Boolean enableManageMv) {
            this.enableManageMv = enableManageMv;
            return this;
        }
        public Boolean getEnableManageMv() {
            return this.enableManageMv;
        }

        public GetInstanceFeatureGateResponseBodyData setFullManagedSecurityGroup(Boolean fullManagedSecurityGroup) {
            this.fullManagedSecurityGroup = fullManagedSecurityGroup;
            return this;
        }
        public Boolean getFullManagedSecurityGroup() {
            return this.fullManagedSecurityGroup;
        }

        public GetInstanceFeatureGateResponseBodyData setMountDlfMetaToken(Boolean mountDlfMetaToken) {
            this.mountDlfMetaToken = mountDlfMetaToken;
            return this;
        }
        public Boolean getMountDlfMetaToken() {
            return this.mountDlfMetaToken;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportAddConfigTypes(java.util.List<String> supportAddConfigTypes) {
            this.supportAddConfigTypes = supportAddConfigTypes;
            return this;
        }
        public java.util.List<String> getSupportAddConfigTypes() {
            return this.supportAddConfigTypes;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportBackup(Boolean supportBackup) {
            this.supportBackup = supportBackup;
            return this;
        }
        public Boolean getSupportBackup() {
            return this.supportBackup;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportConvertComputeFreeToPostPaid(Boolean supportConvertComputeFreeToPostPaid) {
            this.supportConvertComputeFreeToPostPaid = supportConvertComputeFreeToPostPaid;
            return this;
        }
        public Boolean getSupportConvertComputeFreeToPostPaid() {
            return this.supportConvertComputeFreeToPostPaid;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportCreateAgent(Boolean supportCreateAgent) {
            this.supportCreateAgent = supportCreateAgent;
            return this;
        }
        public Boolean getSupportCreateAgent() {
            return this.supportCreateAgent;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportCreateNonStandardNodeGroup(Boolean supportCreateNonStandardNodeGroup) {
            this.supportCreateNonStandardNodeGroup = supportCreateNonStandardNodeGroup;
            return this;
        }
        public Boolean getSupportCreateNonStandardNodeGroup() {
            return this.supportCreateNonStandardNodeGroup;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportEed(Boolean supportEed) {
            this.supportEed = supportEed;
            return this;
        }
        public Boolean getSupportEed() {
            return this.supportEed;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportEnableAi(Boolean supportEnableAi) {
            this.supportEnableAi = supportEnableAi;
            return this;
        }
        public Boolean getSupportEnableAi() {
            return this.supportEnableAi;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportEnableSSL(Boolean supportEnableSSL) {
            this.supportEnableSSL = supportEnableSSL;
            return this;
        }
        public Boolean getSupportEnableSSL() {
            return this.supportEnableSSL;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportFastModeModifyConfig(Boolean supportFastModeModifyConfig) {
            this.supportFastModeModifyConfig = supportFastModeModifyConfig;
            return this;
        }
        public Boolean getSupportFastModeModifyConfig() {
            return this.supportFastModeModifyConfig;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportFastModeModifyResource(Boolean supportFastModeModifyResource) {
            this.supportFastModeModifyResource = supportFastModeModifyResource;
            return this;
        }
        public Boolean getSupportFastModeModifyResource() {
            return this.supportFastModeModifyResource;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportFastRestart(Boolean supportFastRestart) {
            this.supportFastRestart = supportFastRestart;
            return this;
        }
        public Boolean getSupportFastRestart() {
            return this.supportFastRestart;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportFeGateway(Boolean supportFeGateway) {
            this.supportFeGateway = supportFeGateway;
            return this;
        }
        public Boolean getSupportFeGateway() {
            return this.supportFeGateway;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportHostAlias(Boolean supportHostAlias) {
            this.supportHostAlias = supportHostAlias;
            return this;
        }
        public Boolean getSupportHostAlias() {
            return this.supportHostAlias;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportModifyTimezone(Boolean supportModifyTimezone) {
            this.supportModifyTimezone = supportModifyTimezone;
            return this;
        }
        public Boolean getSupportModifyTimezone() {
            return this.supportModifyTimezone;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportMultiAZ(Boolean supportMultiAZ) {
            this.supportMultiAZ = supportMultiAZ;
            return this;
        }
        public Boolean getSupportMultiAZ() {
            return this.supportMultiAZ;
        }

        public GetInstanceFeatureGateResponseBodyData setUseComputeNode(Boolean useComputeNode) {
            this.useComputeNode = useComputeNode;
            return this;
        }
        public Boolean getUseComputeNode() {
            return this.useComputeNode;
        }

        public GetInstanceFeatureGateResponseBodyData setKvComputeGroupUnavailableReason(String kvComputeGroupUnavailableReason) {
            this.kvComputeGroupUnavailableReason = kvComputeGroupUnavailableReason;
            return this;
        }
        public String getKvComputeGroupUnavailableReason() {
            return this.kvComputeGroupUnavailableReason;
        }

        public GetInstanceFeatureGateResponseBodyData setManagedKvVolumeSets(java.util.List<GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets> managedKvVolumeSets) {
            this.managedKvVolumeSets = managedKvVolumeSets;
            return this;
        }
        public java.util.List<GetInstanceFeatureGateResponseBodyDataManagedKvVolumeSets> getManagedKvVolumeSets() {
            return this.managedKvVolumeSets;
        }

        public GetInstanceFeatureGateResponseBodyData setMultimodalComputeGroupUnavailableReason(String multimodalComputeGroupUnavailableReason) {
            this.multimodalComputeGroupUnavailableReason = multimodalComputeGroupUnavailableReason;
            return this;
        }
        public String getMultimodalComputeGroupUnavailableReason() {
            return this.multimodalComputeGroupUnavailableReason;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportCompactionService(Boolean supportCompactionService) {
            this.supportCompactionService = supportCompactionService;
            return this;
        }
        public Boolean getSupportCompactionService() {
            return this.supportCompactionService;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportCompactionServiceWhiteList(Boolean supportCompactionServiceWhiteList) {
            this.supportCompactionServiceWhiteList = supportCompactionServiceWhiteList;
            return this;
        }
        public Boolean getSupportCompactionServiceWhiteList() {
            return this.supportCompactionServiceWhiteList;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportKvComputeGroup(Boolean supportKvComputeGroup) {
            this.supportKvComputeGroup = supportKvComputeGroup;
            return this;
        }
        public Boolean getSupportKvComputeGroup() {
            return this.supportKvComputeGroup;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportLoadBasedAutoScaling(Boolean supportLoadBasedAutoScaling) {
            this.supportLoadBasedAutoScaling = supportLoadBasedAutoScaling;
            return this;
        }
        public Boolean getSupportLoadBasedAutoScaling() {
            return this.supportLoadBasedAutoScaling;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportMultimodalComputeGroup(Boolean supportMultimodalComputeGroup) {
            this.supportMultimodalComputeGroup = supportMultimodalComputeGroup;
            return this;
        }
        public Boolean getSupportMultimodalComputeGroup() {
            return this.supportMultimodalComputeGroup;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportSplitKvDisks(Boolean supportSplitKvDisks) {
            this.supportSplitKvDisks = supportSplitKvDisks;
            return this;
        }
        public Boolean getSupportSplitKvDisks() {
            return this.supportSplitKvDisks;
        }

        public GetInstanceFeatureGateResponseBodyData setSupportedWarehouseTypes(java.util.List<String> supportedWarehouseTypes) {
            this.supportedWarehouseTypes = supportedWarehouseTypes;
            return this;
        }
        public java.util.List<String> getSupportedWarehouseTypes() {
            return this.supportedWarehouseTypes;
        }

    }

}
