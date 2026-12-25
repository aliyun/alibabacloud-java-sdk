// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayFileShareRequest extends TeaModel {
    /**
     * <p>Specifies whether Windows access-based enumeration (ABE) is enabled for the file share over the SMB protocol. This feature takes effect only when the WindowsAcl parameter is set to true. Valid values:</p>
     * <ul>
     * <li>false (default): no</li>
     * <li>true: yes</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.0.45 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AccessBasedEnumeration")
    public Boolean accessBasedEnumeration;

    /**
     * <p>The maximum upload speed of the file share. Unit: MB/s. Valid values: 0 to 1280. Default value: 0, which indicates no limit.</p>
     * <blockquote>
     * <p>If the maximum write speed is limited, the maximum upload speed cannot be less than the maximum write speed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("BackendLimit")
    public Integer backendLimit;

    /**
     * <p>The virtual mount IP address bound to the share. This parameter is used only for high-availability gateways.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.0.10</p>
     */
    @NameInMap("BindIPAddr")
    public String bindIPAddr;

    /**
     * <p>Specifies whether the file share is browsable over the SMB protocol, which means whether it can be discovered in Network Neighborhood. Valid values:</p>
     * <ul>
     * <li><p>true (default): yes</p>
     * </li>
     * <li><p>false: no</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter is invalid for the NFS protocol.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Browsable")
    public Boolean browsable;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     */
    @NameInMap("BucketInfos")
    public java.util.List<CreateGatewayFileShareRequestBucketInfos> bucketInfos;

    /**
     * <p>Specifies whether to enable multi-bucket aggregation. A value of false indicates that multi-bucket aggregation is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("BucketStub")
    public Boolean bucketStub;

    /**
     * <p>Specifies whether to read data directly from OSS. Valid values:</p>
     * <ul>
     * <li><p>true: yes</p>
     * </li>
     * <li><p>false (default): no</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("BypassCacheRead")
    public Boolean bypassCacheRead;

    /**
     * <p>The cache mode of the file share. Valid values:</p>
     * <ul>
     * <li><p>Cache: cache mode</p>
     * </li>
     * <li><p>Sync: replication mode</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Cache</p>
     */
    @NameInMap("CacheMode")
    public String cacheMode;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>xxxxx</p>
     */
    @NameInMap("ClientSideCmk")
    public String clientSideCmk;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ClientSideEncryption")
    public Boolean clientSideEncryption;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DirectIO")
    public Boolean directIO;

    /**
     * <p>The maximum download speed of the file share. Unit: MB/s. Valid values: 0 to 1280. A value of 0 indicates no limit.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter can be configured only in replication mode when file data download is enabled. - This parameter takes effect only when reverse synchronization is enabled for the file share or the file share is added to an express synchronization group. - This parameter is supported by gateways of version 1.3.0 or later.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("DownloadLimit")
    public Integer downloadLimit;

    /**
     * <p>Specifies whether upload optimization is enabled for the file share. This feature is suitable for scenarios where data is used for pure backup to the cloud. Valid values:</p>
     * <ul>
     * <li>false (default): no</li>
     * <li>true: yes</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.0.39 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("FastReclaim")
    public Boolean fastReclaim;

    /**
     * <p>The maximum write speed of the file share. Unit: MB/s. Valid values: 0 to 1280. Default value: 0, which indicates no limit.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("FrontendLimit")
    public Integer frontendLimit;

    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbvq***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>Specifies whether delete operations are ignored for the file share. If this feature is enabled, deleting a file on the gateway does not delete the corresponding file in OSS. Valid values:</p>
     * <ul>
     * <li>false (default): no</li>
     * <li>true: yes</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.0.40 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IgnoreDelete")
    public Boolean ignoreDelete;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated. Do not set this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InPlace")
    public Boolean inPlace;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("KmsRotatePeriod")
    public Long kmsRotatePeriod;

    /**
     * <p>The synchronization latency, which is the delay for synchronizing data from the local cache of the gateway to OSS. Unit: seconds. Valid values: 5 to 120. Default value: 5.</p>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.0.40 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("LagPeriod")
    public Long lagPeriod;

    /**
     * <p>The internal device name of the cache disk used by the file share. You can call the DescribeGatewayCaches operation to obtain the device name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/dev/vdb</p>
     */
    @NameInMap("LocalFilePath")
    public String localFilePath;

    /**
     * <p>The name of the file share. The name must be 1 to 255 characters in length and can contain uppercase and lowercase letters, digits, periods (.), underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex***</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether NFS v4 optimization is enabled for the file share over the NFS protocol to improve the efficiency of mounting and uploading. Valid values:</p>
     * <ul>
     * <li><p>false (default): no</p>
     * </li>
     * <li><p>true: yes</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>After this feature is enabled, mounting over NFS v3 is not supported. This parameter is supported by gateways of version 1.2.0 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("NfsV4Optimization")
    public Boolean nfsV4Optimization;

    /**
     * <p>The name of the OSS bucket that corresponds to the file share.</p>
     * <blockquote>
     * <ul>
     * <li>File shares do not support OSS buckets of the Cold Archive storage class or OSS buckets that have the back-to-origin feature enabled.</li>
     * <li>If the multi-bucket aggregation feature is enabled, separate multiple bucket names with commas (,).</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testbucket</p>
     */
    @NameInMap("OssBucketName")
    public String ossBucketName;

    /**
     * <p>The region where the OSS bucket that corresponds to the file share is located.</p>
     * <blockquote>
     * <ul>
     * <li>If the gateway version is 2.0.0 or later and this parameter is correctly specified, the gateway uses the OSS v4 signature algorithm to access data in the OSS bucket.</li>
     * <li>If the gateway version is earlier than 2.0.0 or this parameter is not correctly specified, the gateway uses the OSS v1 signature algorithm to access data in the OSS bucket.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OssBucketRegionId")
    public String ossBucketRegionId;

    /**
     * <p>Specifies whether SSL access to the OSS bucket is enabled for the file share. Valid values:</p>
     * <ul>
     * <li><p>true (default): yes</p>
     * </li>
     * <li><p>false: no</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("OssBucketSsl")
    public Boolean ossBucketSsl;

    /**
     * <p>The endpoint of the region where the OSS bucket that corresponds to the file share is located.</p>
     * <blockquote>
     * <p>You can use an internal network or public endpoint. If the OSS bucket and the gateway are in the same region, use an internal network endpoint, such as oss-cn-hangzhou-internal.aliyuncs.com.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou-internal.aliyuncs.com</p>
     */
    @NameInMap("OssEndpoint")
    public String ossEndpoint;

    /**
     * <p>The collection of directory paths that use replication mode. Only the specified directories use replication mode.</p>
     * <blockquote>
     * <p>To configure this parameter, contact Alibaba Cloud to apply for whitelist access.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("PartialSyncPaths")
    public String partialSyncPaths;

    /**
     * <p>The subdirectory path in the OSS bucket that corresponds to the file share. If this parameter is left empty, the root directory of the bucket is used.</p>
     * 
     * <strong>example:</strong>
     * <p>test1</p>
     */
    @NameInMap("PathPrefix")
    public String pathPrefix;

    /**
     * <p>The reverse synchronization interval for the file share. Valid values: 15 to 36000.</p>
     * <blockquote>
     * <p>If replication mode and reverse synchronization with file data download are enabled, the valid values are 3600 to 36000.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>4500</p>
     */
    @NameInMap("PollingInterval")
    public Integer pollingInterval;

    /**
     * <p>The list of clients that have read-only permissions on the file share over the NFS protocol. You can specify IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>12.12.12.12</p>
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
     * <p>userA，userB</p>
     */
    @NameInMap("ReadOnlyUserList")
    public String readOnlyUserList;

    /**
     * <p>The list of clients that have read and write permissions on the file share over the NFS protocol. You can specify IP addresses or IP address ranges. Separate multiple clients with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>12.12.12.12</p>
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
     * <p>user1，user2</p>
     */
    @NameInMap("ReadWriteUserList")
    public String readWriteUserList;

    /**
     * <p>Specifies whether reverse synchronization is enabled for the file share. Valid values:</p>
     * <ul>
     * <li><p>false (default): no</p>
     * </li>
     * <li><p>true: yes</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RemoteSync")
    public Boolean remoteSync;

    /**
     * <p>Specifies whether to download file data in replication mode. Valid values:</p>
     * <ul>
     * <li>false (default): no</li>
     * <li>true: yes</li>
     * </ul>
     * <blockquote>
     * <p>This parameter takes effect only when reverse synchronization is enabled for the share or the share is added to an express synchronization group.</p>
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
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>AES256</p>
     */
    @NameInMap("ServerSideAlgorithm")
    public String serverSideAlgorithm;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>xxxxx</p>
     */
    @NameInMap("ServerSideCmk")
    public String serverSideCmk;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ServerSideEncryption")
    public Boolean serverSideEncryption;

    /**
     * <p>The file share protocol. Valid values:</p>
     * <ul>
     * <li><p>NFS</p>
     * </li>
     * <li><p>SMB</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFS</p>
     */
    @NameInMap("ShareProtocol")
    public String shareProtocol;

    /**
     * <p>The user mapping for the file share over the NFS protocol. Valid values:</p>
     * <ul>
     * <li><p>none (default)</p>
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
     * <p><strong>[Deprecated]</strong> This parameter is deprecated. Do not set this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SupportArchive")
    public Boolean supportArchive;

    /**
     * <p>Specifies whether the transfer acceleration feature is enabled for the file share. This feature requires that transfer acceleration is enabled for the corresponding OSS bucket.</p>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.3.0 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("TransferAcceleration")
    public Boolean transferAcceleration;

    /**
     * <p>Specifies whether permission control by using Windows access control lists (ACLs) is enabled for the file share over the SMB protocol. This feature requires an Active Directory (AD) domain. Valid values:</p>
     * <ul>
     * <li>false (default): no</li>
     * <li>true: yes</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is supported by gateways of version 1.0.45 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WindowsAcl")
    public Boolean windowsAcl;

    public static CreateGatewayFileShareRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayFileShareRequest self = new CreateGatewayFileShareRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayFileShareRequest setAccessBasedEnumeration(Boolean accessBasedEnumeration) {
        this.accessBasedEnumeration = accessBasedEnumeration;
        return this;
    }
    public Boolean getAccessBasedEnumeration() {
        return this.accessBasedEnumeration;
    }

    public CreateGatewayFileShareRequest setBackendLimit(Integer backendLimit) {
        this.backendLimit = backendLimit;
        return this;
    }
    public Integer getBackendLimit() {
        return this.backendLimit;
    }

    public CreateGatewayFileShareRequest setBindIPAddr(String bindIPAddr) {
        this.bindIPAddr = bindIPAddr;
        return this;
    }
    public String getBindIPAddr() {
        return this.bindIPAddr;
    }

    public CreateGatewayFileShareRequest setBrowsable(Boolean browsable) {
        this.browsable = browsable;
        return this;
    }
    public Boolean getBrowsable() {
        return this.browsable;
    }

    public CreateGatewayFileShareRequest setBucketInfos(java.util.List<CreateGatewayFileShareRequestBucketInfos> bucketInfos) {
        this.bucketInfos = bucketInfos;
        return this;
    }
    public java.util.List<CreateGatewayFileShareRequestBucketInfos> getBucketInfos() {
        return this.bucketInfos;
    }

    public CreateGatewayFileShareRequest setBucketStub(Boolean bucketStub) {
        this.bucketStub = bucketStub;
        return this;
    }
    public Boolean getBucketStub() {
        return this.bucketStub;
    }

    public CreateGatewayFileShareRequest setBypassCacheRead(Boolean bypassCacheRead) {
        this.bypassCacheRead = bypassCacheRead;
        return this;
    }
    public Boolean getBypassCacheRead() {
        return this.bypassCacheRead;
    }

    public CreateGatewayFileShareRequest setCacheMode(String cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    public String getCacheMode() {
        return this.cacheMode;
    }

    public CreateGatewayFileShareRequest setClientSideCmk(String clientSideCmk) {
        this.clientSideCmk = clientSideCmk;
        return this;
    }
    public String getClientSideCmk() {
        return this.clientSideCmk;
    }

    public CreateGatewayFileShareRequest setClientSideEncryption(Boolean clientSideEncryption) {
        this.clientSideEncryption = clientSideEncryption;
        return this;
    }
    public Boolean getClientSideEncryption() {
        return this.clientSideEncryption;
    }

    public CreateGatewayFileShareRequest setDirectIO(Boolean directIO) {
        this.directIO = directIO;
        return this;
    }
    public Boolean getDirectIO() {
        return this.directIO;
    }

    public CreateGatewayFileShareRequest setDownloadLimit(Integer downloadLimit) {
        this.downloadLimit = downloadLimit;
        return this;
    }
    public Integer getDownloadLimit() {
        return this.downloadLimit;
    }

    public CreateGatewayFileShareRequest setFastReclaim(Boolean fastReclaim) {
        this.fastReclaim = fastReclaim;
        return this;
    }
    public Boolean getFastReclaim() {
        return this.fastReclaim;
    }

    public CreateGatewayFileShareRequest setFrontendLimit(Integer frontendLimit) {
        this.frontendLimit = frontendLimit;
        return this;
    }
    public Integer getFrontendLimit() {
        return this.frontendLimit;
    }

    public CreateGatewayFileShareRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public CreateGatewayFileShareRequest setIgnoreDelete(Boolean ignoreDelete) {
        this.ignoreDelete = ignoreDelete;
        return this;
    }
    public Boolean getIgnoreDelete() {
        return this.ignoreDelete;
    }

    public CreateGatewayFileShareRequest setInPlace(Boolean inPlace) {
        this.inPlace = inPlace;
        return this;
    }
    public Boolean getInPlace() {
        return this.inPlace;
    }

    public CreateGatewayFileShareRequest setKmsRotatePeriod(Long kmsRotatePeriod) {
        this.kmsRotatePeriod = kmsRotatePeriod;
        return this;
    }
    public Long getKmsRotatePeriod() {
        return this.kmsRotatePeriod;
    }

    public CreateGatewayFileShareRequest setLagPeriod(Long lagPeriod) {
        this.lagPeriod = lagPeriod;
        return this;
    }
    public Long getLagPeriod() {
        return this.lagPeriod;
    }

    public CreateGatewayFileShareRequest setLocalFilePath(String localFilePath) {
        this.localFilePath = localFilePath;
        return this;
    }
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    public CreateGatewayFileShareRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateGatewayFileShareRequest setNfsV4Optimization(Boolean nfsV4Optimization) {
        this.nfsV4Optimization = nfsV4Optimization;
        return this;
    }
    public Boolean getNfsV4Optimization() {
        return this.nfsV4Optimization;
    }

    public CreateGatewayFileShareRequest setOssBucketName(String ossBucketName) {
        this.ossBucketName = ossBucketName;
        return this;
    }
    public String getOssBucketName() {
        return this.ossBucketName;
    }

    public CreateGatewayFileShareRequest setOssBucketRegionId(String ossBucketRegionId) {
        this.ossBucketRegionId = ossBucketRegionId;
        return this;
    }
    public String getOssBucketRegionId() {
        return this.ossBucketRegionId;
    }

    public CreateGatewayFileShareRequest setOssBucketSsl(Boolean ossBucketSsl) {
        this.ossBucketSsl = ossBucketSsl;
        return this;
    }
    public Boolean getOssBucketSsl() {
        return this.ossBucketSsl;
    }

    public CreateGatewayFileShareRequest setOssEndpoint(String ossEndpoint) {
        this.ossEndpoint = ossEndpoint;
        return this;
    }
    public String getOssEndpoint() {
        return this.ossEndpoint;
    }

    public CreateGatewayFileShareRequest setPartialSyncPaths(String partialSyncPaths) {
        this.partialSyncPaths = partialSyncPaths;
        return this;
    }
    public String getPartialSyncPaths() {
        return this.partialSyncPaths;
    }

    public CreateGatewayFileShareRequest setPathPrefix(String pathPrefix) {
        this.pathPrefix = pathPrefix;
        return this;
    }
    public String getPathPrefix() {
        return this.pathPrefix;
    }

    public CreateGatewayFileShareRequest setPollingInterval(Integer pollingInterval) {
        this.pollingInterval = pollingInterval;
        return this;
    }
    public Integer getPollingInterval() {
        return this.pollingInterval;
    }

    public CreateGatewayFileShareRequest setReadOnlyClientList(String readOnlyClientList) {
        this.readOnlyClientList = readOnlyClientList;
        return this;
    }
    public String getReadOnlyClientList() {
        return this.readOnlyClientList;
    }

    public CreateGatewayFileShareRequest setReadOnlyUserList(String readOnlyUserList) {
        this.readOnlyUserList = readOnlyUserList;
        return this;
    }
    public String getReadOnlyUserList() {
        return this.readOnlyUserList;
    }

    public CreateGatewayFileShareRequest setReadWriteClientList(String readWriteClientList) {
        this.readWriteClientList = readWriteClientList;
        return this;
    }
    public String getReadWriteClientList() {
        return this.readWriteClientList;
    }

    public CreateGatewayFileShareRequest setReadWriteUserList(String readWriteUserList) {
        this.readWriteUserList = readWriteUserList;
        return this;
    }
    public String getReadWriteUserList() {
        return this.readWriteUserList;
    }

    public CreateGatewayFileShareRequest setRemoteSync(Boolean remoteSync) {
        this.remoteSync = remoteSync;
        return this;
    }
    public Boolean getRemoteSync() {
        return this.remoteSync;
    }

    public CreateGatewayFileShareRequest setRemoteSyncDownload(Boolean remoteSyncDownload) {
        this.remoteSyncDownload = remoteSyncDownload;
        return this;
    }
    public Boolean getRemoteSyncDownload() {
        return this.remoteSyncDownload;
    }

    public CreateGatewayFileShareRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateGatewayFileShareRequest setServerSideAlgorithm(String serverSideAlgorithm) {
        this.serverSideAlgorithm = serverSideAlgorithm;
        return this;
    }
    public String getServerSideAlgorithm() {
        return this.serverSideAlgorithm;
    }

    public CreateGatewayFileShareRequest setServerSideCmk(String serverSideCmk) {
        this.serverSideCmk = serverSideCmk;
        return this;
    }
    public String getServerSideCmk() {
        return this.serverSideCmk;
    }

    public CreateGatewayFileShareRequest setServerSideEncryption(Boolean serverSideEncryption) {
        this.serverSideEncryption = serverSideEncryption;
        return this;
    }
    public Boolean getServerSideEncryption() {
        return this.serverSideEncryption;
    }

    public CreateGatewayFileShareRequest setShareProtocol(String shareProtocol) {
        this.shareProtocol = shareProtocol;
        return this;
    }
    public String getShareProtocol() {
        return this.shareProtocol;
    }

    public CreateGatewayFileShareRequest setSquash(String squash) {
        this.squash = squash;
        return this;
    }
    public String getSquash() {
        return this.squash;
    }

    public CreateGatewayFileShareRequest setSupportArchive(Boolean supportArchive) {
        this.supportArchive = supportArchive;
        return this;
    }
    public Boolean getSupportArchive() {
        return this.supportArchive;
    }

    public CreateGatewayFileShareRequest setTransferAcceleration(Boolean transferAcceleration) {
        this.transferAcceleration = transferAcceleration;
        return this;
    }
    public Boolean getTransferAcceleration() {
        return this.transferAcceleration;
    }

    public CreateGatewayFileShareRequest setWindowsAcl(Boolean windowsAcl) {
        this.windowsAcl = windowsAcl;
        return this;
    }
    public Boolean getWindowsAcl() {
        return this.windowsAcl;
    }

    public static class CreateGatewayFileShareRequestBucketInfos extends TeaModel {
        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou.aliyuncs.com</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>test-aliyun</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        @NameInMap("PathPrefix")
        public String pathPrefix;

        public static CreateGatewayFileShareRequestBucketInfos build(java.util.Map<String, ?> map) throws Exception {
            CreateGatewayFileShareRequestBucketInfos self = new CreateGatewayFileShareRequestBucketInfos();
            return TeaModel.build(map, self);
        }

        public CreateGatewayFileShareRequestBucketInfos setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateGatewayFileShareRequestBucketInfos setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateGatewayFileShareRequestBucketInfos setPathPrefix(String pathPrefix) {
            this.pathPrefix = pathPrefix;
            return this;
        }
        public String getPathPrefix() {
            return this.pathPrefix;
        }

    }

}
