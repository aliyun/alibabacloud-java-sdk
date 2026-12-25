// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class DescribeDifyAttributeResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>427688B8-ADFB-4C4E-9D45-EF5C1FD6E23D</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Root")
    public DescribeDifyAttributeResponseBodyRoot root;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    @NameInMap("Tags")
    public java.util.List<DescribeDifyAttributeResponseBodyTags> tags;

    public static DescribeDifyAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDifyAttributeResponseBody self = new DescribeDifyAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDifyAttributeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeDifyAttributeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public DescribeDifyAttributeResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DescribeDifyAttributeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeDifyAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDifyAttributeResponseBody setRoot(DescribeDifyAttributeResponseBodyRoot root) {
        this.root = root;
        return this;
    }
    public DescribeDifyAttributeResponseBodyRoot getRoot() {
        return this.root;
    }

    public DescribeDifyAttributeResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeDifyAttributeResponseBody setTags(java.util.List<DescribeDifyAttributeResponseBodyTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<DescribeDifyAttributeResponseBodyTags> getTags() {
        return this.tags;
    }

    public static class DescribeDifyAttributeResponseBodyRoot extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>DIFY</p>
         */
        @NameInMap("AppType")
        public String appType;

        /**
         * <strong>example:</strong>
         * <p>92748163-af62-4ca4-ad85-1****</p>
         */
        @NameInMap("AppUuid")
        public String appUuid;

        /**
         * <strong>example:</strong>
         * <p>vsw-abcdefg123</p>
         */
        @NameInMap("BackupVSwitchId")
        public String backupVSwitchId;

        /**
         * <strong>example:</strong>
         * <p>ABCD</p>
         */
        @NameInMap("BillingInstanceId")
        public String billingInstanceId;

        /**
         * <strong>example:</strong>
         * <p>PREPAY</p>
         */
        @NameInMap("ChargeType")
        public String chargeType;

        /**
         * <strong>example:</strong>
         * <p>Host</p>
         */
        @NameInMap("DbManageType")
        public String dbManageType;

        /**
         * <strong>example:</strong>
         * <p>3212</p>
         */
        @NameInMap("DbResourceId")
        public Integer dbResourceId;

        /**
         * <strong>example:</strong>
         * <p>dbAlias</p>
         */
        @NameInMap("DbResourceName")
        public String dbResourceName;

        /**
         * <strong>example:</strong>
         * <p>PostgreSQL</p>
         */
        @NameInMap("DbResourceSpec")
        public String dbResourceSpec;

        /**
         * <strong>example:</strong>
         * <p>abc1-def2-ghi3-jkl4</p>
         */
        @NameInMap("DifyInstanceId")
        public String difyInstanceId;

        /**
         * <strong>example:</strong>
         * <p>This is dify instance</p>
         */
        @NameInMap("DifyInstanceName")
        public String difyInstanceName;

        /**
         * <strong>example:</strong>
         * <p>Community</p>
         */
        @NameInMap("Edition")
        public String edition;

        /**
         * <strong>example:</strong>
         * <p>20251201</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <strong>example:</strong>
         * <p>3213</p>
         */
        @NameInMap("KvStoreResourceId")
        public Integer kvStoreResourceId;

        /**
         * <strong>example:</strong>
         * <p>kvAlias</p>
         */
        @NameInMap("KvStoreResourceName")
        public String kvStoreResourceName;

        /**
         * <strong>example:</strong>
         * <p>REDIS</p>
         */
        @NameInMap("KvStoreResourceSpec")
        public String kvStoreResourceSpec;

        /**
         * <strong>example:</strong>
         * <p>1.13.x</p>
         */
        @NameInMap("MajorVersion")
        public String majorVersion;

        /**
         * <strong>example:</strong>
         * <p>cn-chengdu</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Replicas")
        public String replicas;

        /**
         * <strong>example:</strong>
         * <p>12CU</p>
         */
        @NameInMap("ResourceQuota")
        public String resourceQuota;

        /**
         * <strong>example:</strong>
         * <p>sg-abcdefg123</p>
         */
        @NameInMap("SecurityGroupId")
        public String securityGroupId;

        /**
         * <strong>example:</strong>
         * <p>DEPLOYED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <strong>example:</strong>
         * <p>ESSD</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        /**
         * <strong>example:</strong>
         * <p>vsw-abcdefg123</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <strong>example:</strong>
         * <p>3214</p>
         */
        @NameInMap("VectordbResourceId")
        public Integer vectordbResourceId;

        /**
         * <strong>example:</strong>
         * <p>vectorAlias</p>
         */
        @NameInMap("VectordbResourceName")
        public String vectordbResourceName;

        /**
         * <strong>example:</strong>
         * <p>ADB-PG</p>
         */
        @NameInMap("VectordbResourceSpec")
        public String vectordbResourceSpec;

        /**
         * <strong>example:</strong>
         * <p>vpc-abcdefg123</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        /**
         * <strong>example:</strong>
         * <p>cn-beijing-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeDifyAttributeResponseBodyRoot build(java.util.Map<String, ?> map) throws Exception {
            DescribeDifyAttributeResponseBodyRoot self = new DescribeDifyAttributeResponseBodyRoot();
            return TeaModel.build(map, self);
        }

        public DescribeDifyAttributeResponseBodyRoot setAppType(String appType) {
            this.appType = appType;
            return this;
        }
        public String getAppType() {
            return this.appType;
        }

        public DescribeDifyAttributeResponseBodyRoot setAppUuid(String appUuid) {
            this.appUuid = appUuid;
            return this;
        }
        public String getAppUuid() {
            return this.appUuid;
        }

        public DescribeDifyAttributeResponseBodyRoot setBackupVSwitchId(String backupVSwitchId) {
            this.backupVSwitchId = backupVSwitchId;
            return this;
        }
        public String getBackupVSwitchId() {
            return this.backupVSwitchId;
        }

        public DescribeDifyAttributeResponseBodyRoot setBillingInstanceId(String billingInstanceId) {
            this.billingInstanceId = billingInstanceId;
            return this;
        }
        public String getBillingInstanceId() {
            return this.billingInstanceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public DescribeDifyAttributeResponseBodyRoot setDbManageType(String dbManageType) {
            this.dbManageType = dbManageType;
            return this;
        }
        public String getDbManageType() {
            return this.dbManageType;
        }

        public DescribeDifyAttributeResponseBodyRoot setDbResourceId(Integer dbResourceId) {
            this.dbResourceId = dbResourceId;
            return this;
        }
        public Integer getDbResourceId() {
            return this.dbResourceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setDbResourceName(String dbResourceName) {
            this.dbResourceName = dbResourceName;
            return this;
        }
        public String getDbResourceName() {
            return this.dbResourceName;
        }

        public DescribeDifyAttributeResponseBodyRoot setDbResourceSpec(String dbResourceSpec) {
            this.dbResourceSpec = dbResourceSpec;
            return this;
        }
        public String getDbResourceSpec() {
            return this.dbResourceSpec;
        }

        public DescribeDifyAttributeResponseBodyRoot setDifyInstanceId(String difyInstanceId) {
            this.difyInstanceId = difyInstanceId;
            return this;
        }
        public String getDifyInstanceId() {
            return this.difyInstanceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setDifyInstanceName(String difyInstanceName) {
            this.difyInstanceName = difyInstanceName;
            return this;
        }
        public String getDifyInstanceName() {
            return this.difyInstanceName;
        }

        public DescribeDifyAttributeResponseBodyRoot setEdition(String edition) {
            this.edition = edition;
            return this;
        }
        public String getEdition() {
            return this.edition;
        }

        public DescribeDifyAttributeResponseBodyRoot setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public DescribeDifyAttributeResponseBodyRoot setKvStoreResourceId(Integer kvStoreResourceId) {
            this.kvStoreResourceId = kvStoreResourceId;
            return this;
        }
        public Integer getKvStoreResourceId() {
            return this.kvStoreResourceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setKvStoreResourceName(String kvStoreResourceName) {
            this.kvStoreResourceName = kvStoreResourceName;
            return this;
        }
        public String getKvStoreResourceName() {
            return this.kvStoreResourceName;
        }

        public DescribeDifyAttributeResponseBodyRoot setKvStoreResourceSpec(String kvStoreResourceSpec) {
            this.kvStoreResourceSpec = kvStoreResourceSpec;
            return this;
        }
        public String getKvStoreResourceSpec() {
            return this.kvStoreResourceSpec;
        }

        public DescribeDifyAttributeResponseBodyRoot setMajorVersion(String majorVersion) {
            this.majorVersion = majorVersion;
            return this;
        }
        public String getMajorVersion() {
            return this.majorVersion;
        }

        public DescribeDifyAttributeResponseBodyRoot setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeDifyAttributeResponseBodyRoot setReplicas(String replicas) {
            this.replicas = replicas;
            return this;
        }
        public String getReplicas() {
            return this.replicas;
        }

        public DescribeDifyAttributeResponseBodyRoot setResourceQuota(String resourceQuota) {
            this.resourceQuota = resourceQuota;
            return this;
        }
        public String getResourceQuota() {
            return this.resourceQuota;
        }

        public DescribeDifyAttributeResponseBodyRoot setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public DescribeDifyAttributeResponseBodyRoot setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDifyAttributeResponseBodyRoot setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public DescribeDifyAttributeResponseBodyRoot setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public DescribeDifyAttributeResponseBodyRoot setVectordbResourceId(Integer vectordbResourceId) {
            this.vectordbResourceId = vectordbResourceId;
            return this;
        }
        public Integer getVectordbResourceId() {
            return this.vectordbResourceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setVectordbResourceName(String vectordbResourceName) {
            this.vectordbResourceName = vectordbResourceName;
            return this;
        }
        public String getVectordbResourceName() {
            return this.vectordbResourceName;
        }

        public DescribeDifyAttributeResponseBodyRoot setVectordbResourceSpec(String vectordbResourceSpec) {
            this.vectordbResourceSpec = vectordbResourceSpec;
            return this;
        }
        public String getVectordbResourceSpec() {
            return this.vectordbResourceSpec;
        }

        public DescribeDifyAttributeResponseBodyRoot setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribeDifyAttributeResponseBodyRoot setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public DescribeDifyAttributeResponseBodyRoot setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeDifyAttributeResponseBodyTags extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>Key</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <strong>example:</strong>
         * <p>Value</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static DescribeDifyAttributeResponseBodyTags build(java.util.Map<String, ?> map) throws Exception {
            DescribeDifyAttributeResponseBodyTags self = new DescribeDifyAttributeResponseBodyTags();
            return TeaModel.build(map, self);
        }

        public DescribeDifyAttributeResponseBodyTags setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public DescribeDifyAttributeResponseBodyTags setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

}
