// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class CacheService extends TeaModel {
    /**
     * <p>The list of cache information for data sources connected to the cache service. Each element corresponds to a data source and its access port.</p>
     */
    @NameInMap("CacheInfos")
    public java.util.List<CacheInfo> cacheInfos;

    /**
     * <p>The ID of the cache service, which uniquely identifies the cache service.</p>
     * 
     * <strong>example:</strong>
     * <p>cachea1b2c3d4e5f</p>
     */
    @NameInMap("CacheServiceId")
    public String cacheServiceId;

    /**
     * <p>The ID of the cluster where the cache service is deployed.</p>
     * 
     * <strong>example:</strong>
     * <p>c1a2b3c4d5e6f7a8b9c0d1e2f3a4b5c6</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The ID of the resource quota that created the cache service.</p>
     * 
     * <strong>example:</strong>
     * <p>quota1a2b3c4d5e6</p>
     */
    @NameInMap("CreatedBy")
    public String createdBy;

    /**
     * <p>The creation time of the cache service, in UTC and ISO 8601 format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-10T03:17:31Z</p>
     */
    @NameInMap("GmtCreated")
    public String gmtCreated;

    /**
     * <p>Indicates whether the service discovery of the cache service is in shard mode.</p>
     */
    @NameInMap("IsSharded")
    public Boolean isSharded;

    /**
     * <p>The type of RDMA network interface controller (NIC) used by the cache service. This parameter is returned only when SupportRDMA is true. Valid values: eic for EIC NIC, and mlx for Mellanox NIC. If RDMA is disabled, this parameter is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>eic</p>
     */
    @NameInMap("NetworkType")
    public String networkType;

    /**
     * <p>The ID of the resource quota to which the cache service belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>quota1a2b3c4d5e6</p>
     */
    @NameInMap("QuotaId")
    public String quotaId;

    /**
     * <p>The cache service configuration.</p>
     */
    @NameInMap("Settings")
    public CacheServiceSettings settings;

    /**
     * <p>The current status of the cache service.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the cache service supports access over an RDMA network.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SupportRDMA")
    public Boolean supportRDMA;

    /**
     * <p>The list of client quota IDs that are allowed to access the cache service.</p>
     */
    @NameInMap("SupportedClientQuotaIds")
    public java.util.List<String> supportedClientQuotaIds;

    /**
     * <p>The ID of the tenant to which the cache service belongs, which is the Alibaba Cloud account ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("TenantId")
    public String tenantId;

    /**
     * <p>The ID of the user who created the cache service.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012345678</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>The user VPC network information where the cache service is deployed, including configurations such as the VPC, vSwitch, and security group.</p>
     */
    @NameInMap("UserVpc")
    public UserVpc userVpc;

    public static CacheService build(java.util.Map<String, ?> map) throws Exception {
        CacheService self = new CacheService();
        return TeaModel.build(map, self);
    }

    public CacheService setCacheInfos(java.util.List<CacheInfo> cacheInfos) {
        this.cacheInfos = cacheInfos;
        return this;
    }
    public java.util.List<CacheInfo> getCacheInfos() {
        return this.cacheInfos;
    }

    public CacheService setCacheServiceId(String cacheServiceId) {
        this.cacheServiceId = cacheServiceId;
        return this;
    }
    public String getCacheServiceId() {
        return this.cacheServiceId;
    }

    public CacheService setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public CacheService setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CacheService setGmtCreated(String gmtCreated) {
        this.gmtCreated = gmtCreated;
        return this;
    }
    public String getGmtCreated() {
        return this.gmtCreated;
    }

    public CacheService setIsSharded(Boolean isSharded) {
        this.isSharded = isSharded;
        return this;
    }
    public Boolean getIsSharded() {
        return this.isSharded;
    }

    public CacheService setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }
    public String getNetworkType() {
        return this.networkType;
    }

    public CacheService setQuotaId(String quotaId) {
        this.quotaId = quotaId;
        return this;
    }
    public String getQuotaId() {
        return this.quotaId;
    }

    public CacheService setSettings(CacheServiceSettings settings) {
        this.settings = settings;
        return this;
    }
    public CacheServiceSettings getSettings() {
        return this.settings;
    }

    public CacheService setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CacheService setSupportRDMA(Boolean supportRDMA) {
        this.supportRDMA = supportRDMA;
        return this;
    }
    public Boolean getSupportRDMA() {
        return this.supportRDMA;
    }

    public CacheService setSupportedClientQuotaIds(java.util.List<String> supportedClientQuotaIds) {
        this.supportedClientQuotaIds = supportedClientQuotaIds;
        return this;
    }
    public java.util.List<String> getSupportedClientQuotaIds() {
        return this.supportedClientQuotaIds;
    }

    public CacheService setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public CacheService setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public CacheService setUserVpc(UserVpc userVpc) {
        this.userVpc = userVpc;
        return this;
    }
    public UserVpc getUserVpc() {
        return this.userVpc;
    }

    public static class CacheServiceSettings extends TeaModel {
        /**
         * <p>Specifies whether the distributed metadata cache is enabled. Default value: false.</p>
         */
        @NameInMap("SupportMetadataCache")
        public Boolean supportMetadataCache;

        public static CacheServiceSettings build(java.util.Map<String, ?> map) throws Exception {
            CacheServiceSettings self = new CacheServiceSettings();
            return TeaModel.build(map, self);
        }

        public CacheServiceSettings setSupportMetadataCache(Boolean supportMetadataCache) {
            this.supportMetadataCache = supportMetadataCache;
            return this;
        }
        public Boolean getSupportMetadataCache() {
            return this.supportMetadataCache;
        }

    }

}
