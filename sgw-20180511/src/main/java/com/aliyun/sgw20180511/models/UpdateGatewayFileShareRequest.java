// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class UpdateGatewayFileShareRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable Windows access-based enumeration (ABE) over the SMB protocol. This parameter takes effect only when the `WindowsAcl` parameter is set to `true`. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter is available for file gateways that run version 1.0.45 or later.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AccessBasedEnumeration")
    public Boolean accessBasedEnumeration;

    /**
     * <p>The maximum upload speed of the file share, in MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
     * <blockquote>
     * <p>If you also set FrontendLimit, the value of BackendLimit cannot be less than the value of FrontendLimit.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("BackendLimit")
    public Integer backendLimit;

    /**
     * <p>Specifies whether the file share is browsable over the SMB protocol. A browsable file share can be discovered in Network Neighborhood. Valid values:</p>
     * <ul>
     * <li><p>true (default): Yes.</p>
     * </li>
     * <li><p>false: No.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter is invalid for the NFS protocol.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Browsable")
    public Boolean browsable;

    /**
     * <p>Specifies whether to enable direct OSS reads for the file share. If enabled, data is read directly from OSS without passing through the gateway cache. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This feature is not recommended for most use cases.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("BypassCacheRead")
    public Boolean bypassCacheRead;

    /**
     * <p>The cache mode of the file share. Call the DescribeGatewayFileShares operation to obtain the cache mode. This parameter cannot be modified.</p>
     * 
     * <strong>example:</strong>
     * <p>Cache</p>
     */
    @NameInMap("CacheMode")
    public String cacheMode;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>b1e08822-1e9c-4f8e-9dd1-a740cb200***</p>
     */
    @NameInMap("ClientSideCmk")
    public String clientSideCmk;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ClientSideEncryption")
    public Boolean clientSideEncryption;

    /**
     * <p>Specifies whether to enable Direct I/O (DirectIO) for data transfer on the file share. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DirectIO")
    public Boolean directIO;

    /**
     * <p>The maximum download speed of the file share, in MB/s. Valid values: 0 to 12800. A value of 0 indicates no limit. This parameter can be set only if the file share is in replication mode and file data download is enabled. This parameter is available for file gateways that run version 1.3.0 or later.</p>
     * <blockquote>
     * <p>This parameter is valid only when remote sync is enabled for the file share or the file share is added to an express synchronization group.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DownloadLimit")
    public Integer downloadLimit;

    /**
     * <p>Specifies whether to enable upload optimization for the file share. This feature is suitable for scenarios where data is only backed up to the cloud. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter is available for file gateways that run version 1.0.39 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("FastReclaim")
    public Boolean fastReclaim;

    /**
     * <p>The maximum write speed of the file share, in MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("FrontendLimit")
    public Integer frontendLimit;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000c6hshwukkbryp****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>Specifies whether to ignore file deletions. If this feature is enabled, deleting a file on the gateway does not delete the corresponding file in OSS. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter is available for file gateways that run version 1.0.40 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IgnoreDelete")
    public Boolean ignoreDelete;

    /**
     * <p>This parameter is deprecated. Do not set this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InPlace")
    public Boolean inPlace;

    /**
     * <p>The ID of the file share. Call the DescribeGatewayFileShares operation to obtain the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFStest</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("KmsRotatePeriod")
    public Long kmsRotatePeriod;

    /**
     * <p>The synchronization latency, in seconds. This is the delay for synchronizing the gateway&quot;s local cache with OSS. Valid values: 5 to 120. The default value is 5.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is available for file gateways that run version 1.0.40 or later.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("LagPeriod")
    public Long lagPeriod;

    /**
     * <p>The name of the file share. Call the DescribeGatewayFileShares operation to obtain the name. This parameter cannot be modified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether to enable NFSv4 optimization to improve mount and upload efficiency over the NFS protocol. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>After you enable this feature, you cannot mount the file share using NFSv3. This parameter is available for file gateways that run version 1.2.0 or later.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("NfsV4Optimization")
    public Boolean nfsV4Optimization;

    /**
     * <p>The remote sync interval, in seconds. This parameter is required if you enable remote sync. Valid values: 15 to 36000.</p>
     * <blockquote>
     * <p>If the file share is in replication mode and remote sync is enabled to download file data, the valid values are 3600 to 36000.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>36000</p>
     */
    @NameInMap("PollingInterval")
    public Integer pollingInterval;

    /**
     * <p>The list of clients that have read-only permissions on the file share over the NFS protocol. The clients can be IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>172.16.146.100</p>
     */
    @NameInMap("ReadOnlyClientList")
    public String readOnlyClientList;

    /**
     * <p>The list of users who have read-only permissions on the file share over the SMB protocol. Separate multiple users with commas (,).</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is invalid for the NFS protocol.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>user1,user2</p>
     */
    @NameInMap("ReadOnlyUserList")
    public String readOnlyUserList;

    /**
     * <p>The list of clients that have read and write permissions on the file share over the NFS protocol. The clients can be IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>172.16.146.100</p>
     */
    @NameInMap("ReadWriteClientList")
    public String readWriteClientList;

    /**
     * <p>The list of users who have read and write permissions on the file share over the SMB protocol. Separate multiple users with commas (,).</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is invalid for the NFS protocol.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>user1,user2</p>
     */
    @NameInMap("ReadWriteUserList")
    public String readWriteUserList;

    /**
     * <p>Specifies whether to enable remote sync for the file share. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RemoteSync")
    public Boolean remoteSync;

    /**
     * <p>Specifies whether to download file data in replication mode. This parameter is available for file gateways that run version 1.2.0 or later. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter is valid only when remote sync is enabled for the file share or the file share is added to an express synchronization group.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RemoteSyncDownload")
    public Boolean remoteSyncDownload;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>AES256</p>
     */
    @NameInMap("ServerSideAlgorithm")
    public String serverSideAlgorithm;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>b1e08822-1e9c-4f8e-9dd1-a740cb200***</p>
     */
    @NameInMap("ServerSideCmk")
    public String serverSideCmk;

    /**
     * <p>Deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ServerSideEncryption")
    public Boolean serverSideEncryption;

    /**
     * <p>The user mapping for the file share over the NFS protocol. The default value is none. Valid values:</p>
     * <ul>
     * <li><p>none</p>
     * </li>
     * <li><p>root_squash</p>
     * </li>
     * <li><p>all_squash</p>
     * </li>
     * <li><p>all_anonymous</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>none</p>
     */
    @NameInMap("Squash")
    public String squash;

    /**
     * <p>Specifies whether to enable transfer acceleration for the file share. The corresponding OSS bucket must also have transfer acceleration enabled.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is available for file gateways that run version 1.3.0 or later.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("TransferAcceleration")
    public Boolean transferAcceleration;

    /**
     * <p>Specifies whether to enable access control through a Windows access control list (ACL) over the SMB protocol. This feature requires an Active Directory (AD) domain. Valid values:</p>
     * <ul>
     * <li><p>false (default): No.</p>
     * </li>
     * <li><p>true: Yes.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter is available for file gateways that run version 1.0.45 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WindowsAcl")
    public Boolean windowsAcl;

    public static UpdateGatewayFileShareRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayFileShareRequest self = new UpdateGatewayFileShareRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayFileShareRequest setAccessBasedEnumeration(Boolean accessBasedEnumeration) {
        this.accessBasedEnumeration = accessBasedEnumeration;
        return this;
    }
    public Boolean getAccessBasedEnumeration() {
        return this.accessBasedEnumeration;
    }

    public UpdateGatewayFileShareRequest setBackendLimit(Integer backendLimit) {
        this.backendLimit = backendLimit;
        return this;
    }
    public Integer getBackendLimit() {
        return this.backendLimit;
    }

    public UpdateGatewayFileShareRequest setBrowsable(Boolean browsable) {
        this.browsable = browsable;
        return this;
    }
    public Boolean getBrowsable() {
        return this.browsable;
    }

    public UpdateGatewayFileShareRequest setBypassCacheRead(Boolean bypassCacheRead) {
        this.bypassCacheRead = bypassCacheRead;
        return this;
    }
    public Boolean getBypassCacheRead() {
        return this.bypassCacheRead;
    }

    public UpdateGatewayFileShareRequest setCacheMode(String cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    public String getCacheMode() {
        return this.cacheMode;
    }

    public UpdateGatewayFileShareRequest setClientSideCmk(String clientSideCmk) {
        this.clientSideCmk = clientSideCmk;
        return this;
    }
    public String getClientSideCmk() {
        return this.clientSideCmk;
    }

    public UpdateGatewayFileShareRequest setClientSideEncryption(Boolean clientSideEncryption) {
        this.clientSideEncryption = clientSideEncryption;
        return this;
    }
    public Boolean getClientSideEncryption() {
        return this.clientSideEncryption;
    }

    public UpdateGatewayFileShareRequest setDirectIO(Boolean directIO) {
        this.directIO = directIO;
        return this;
    }
    public Boolean getDirectIO() {
        return this.directIO;
    }

    public UpdateGatewayFileShareRequest setDownloadLimit(Integer downloadLimit) {
        this.downloadLimit = downloadLimit;
        return this;
    }
    public Integer getDownloadLimit() {
        return this.downloadLimit;
    }

    public UpdateGatewayFileShareRequest setFastReclaim(Boolean fastReclaim) {
        this.fastReclaim = fastReclaim;
        return this;
    }
    public Boolean getFastReclaim() {
        return this.fastReclaim;
    }

    public UpdateGatewayFileShareRequest setFrontendLimit(Integer frontendLimit) {
        this.frontendLimit = frontendLimit;
        return this;
    }
    public Integer getFrontendLimit() {
        return this.frontendLimit;
    }

    public UpdateGatewayFileShareRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public UpdateGatewayFileShareRequest setIgnoreDelete(Boolean ignoreDelete) {
        this.ignoreDelete = ignoreDelete;
        return this;
    }
    public Boolean getIgnoreDelete() {
        return this.ignoreDelete;
    }

    public UpdateGatewayFileShareRequest setInPlace(Boolean inPlace) {
        this.inPlace = inPlace;
        return this;
    }
    public Boolean getInPlace() {
        return this.inPlace;
    }

    public UpdateGatewayFileShareRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public UpdateGatewayFileShareRequest setKmsRotatePeriod(Long kmsRotatePeriod) {
        this.kmsRotatePeriod = kmsRotatePeriod;
        return this;
    }
    public Long getKmsRotatePeriod() {
        return this.kmsRotatePeriod;
    }

    public UpdateGatewayFileShareRequest setLagPeriod(Long lagPeriod) {
        this.lagPeriod = lagPeriod;
        return this;
    }
    public Long getLagPeriod() {
        return this.lagPeriod;
    }

    public UpdateGatewayFileShareRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateGatewayFileShareRequest setNfsV4Optimization(Boolean nfsV4Optimization) {
        this.nfsV4Optimization = nfsV4Optimization;
        return this;
    }
    public Boolean getNfsV4Optimization() {
        return this.nfsV4Optimization;
    }

    public UpdateGatewayFileShareRequest setPollingInterval(Integer pollingInterval) {
        this.pollingInterval = pollingInterval;
        return this;
    }
    public Integer getPollingInterval() {
        return this.pollingInterval;
    }

    public UpdateGatewayFileShareRequest setReadOnlyClientList(String readOnlyClientList) {
        this.readOnlyClientList = readOnlyClientList;
        return this;
    }
    public String getReadOnlyClientList() {
        return this.readOnlyClientList;
    }

    public UpdateGatewayFileShareRequest setReadOnlyUserList(String readOnlyUserList) {
        this.readOnlyUserList = readOnlyUserList;
        return this;
    }
    public String getReadOnlyUserList() {
        return this.readOnlyUserList;
    }

    public UpdateGatewayFileShareRequest setReadWriteClientList(String readWriteClientList) {
        this.readWriteClientList = readWriteClientList;
        return this;
    }
    public String getReadWriteClientList() {
        return this.readWriteClientList;
    }

    public UpdateGatewayFileShareRequest setReadWriteUserList(String readWriteUserList) {
        this.readWriteUserList = readWriteUserList;
        return this;
    }
    public String getReadWriteUserList() {
        return this.readWriteUserList;
    }

    public UpdateGatewayFileShareRequest setRemoteSync(Boolean remoteSync) {
        this.remoteSync = remoteSync;
        return this;
    }
    public Boolean getRemoteSync() {
        return this.remoteSync;
    }

    public UpdateGatewayFileShareRequest setRemoteSyncDownload(Boolean remoteSyncDownload) {
        this.remoteSyncDownload = remoteSyncDownload;
        return this;
    }
    public Boolean getRemoteSyncDownload() {
        return this.remoteSyncDownload;
    }

    public UpdateGatewayFileShareRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public UpdateGatewayFileShareRequest setServerSideAlgorithm(String serverSideAlgorithm) {
        this.serverSideAlgorithm = serverSideAlgorithm;
        return this;
    }
    public String getServerSideAlgorithm() {
        return this.serverSideAlgorithm;
    }

    public UpdateGatewayFileShareRequest setServerSideCmk(String serverSideCmk) {
        this.serverSideCmk = serverSideCmk;
        return this;
    }
    public String getServerSideCmk() {
        return this.serverSideCmk;
    }

    public UpdateGatewayFileShareRequest setServerSideEncryption(Boolean serverSideEncryption) {
        this.serverSideEncryption = serverSideEncryption;
        return this;
    }
    public Boolean getServerSideEncryption() {
        return this.serverSideEncryption;
    }

    public UpdateGatewayFileShareRequest setSquash(String squash) {
        this.squash = squash;
        return this;
    }
    public String getSquash() {
        return this.squash;
    }

    public UpdateGatewayFileShareRequest setTransferAcceleration(Boolean transferAcceleration) {
        this.transferAcceleration = transferAcceleration;
        return this;
    }
    public Boolean getTransferAcceleration() {
        return this.transferAcceleration;
    }

    public UpdateGatewayFileShareRequest setWindowsAcl(Boolean windowsAcl) {
        this.windowsAcl = windowsAcl;
        return this;
    }
    public Boolean getWindowsAcl() {
        return this.windowsAcl;
    }

}
