// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayBlockVolumeRequest extends TeaModel {
    /**
     * <p>The cache mode of the block volume. Default value: Cache. Valid values:</p>
     * <ul>
     * <li><p>Cache: cache mode.</p>
     * </li>
     * <li><p>WriteThrough: write-through mode.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This parameter is required.</li>
     * <li>In cache mode, read and write operations preferentially access the local cache of the gateway. In write-through mode, read and write operations directly access the OSS bucket in the cloud. In most cases, the cache mode provides better read and write performance.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Cache</p>
     */
    @NameInMap("CacheMode")
    public String cacheMode;

    /**
     * <p>Specifies whether to enable Challenge-Handshake Authentication Protocol (CHAP) authentication for iSCSI access to the block volume. Currently, only CHAP inbound authentication is supported.</p>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ChapEnabled")
    public Boolean chapEnabled;

    /**
     * <p>The password for inbound authentication when CHAP authentication is enabled for iSCSI access to the block volume. The password must be 12 to 16 characters in length, and can contain letters, digits, and the following special characters: !, @, #, $, %, ^, &amp;, and *.</p>
     * <blockquote>
     * <p>This parameter does not take effect if CHAP authentication is disabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>chapInPassword</p>
     */
    @NameInMap("ChapInPassword")
    public String chapInPassword;

    /**
     * <p>The username for inbound authentication when CHAP authentication is enabled for iSCSI access to the block volume. The username must be 1 to 32 characters in length, and can contain letters and digits.</p>
     * <blockquote>
     * <p>This parameter does not take effect if CHAP authentication is disabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>chapInUser</p>
     */
    @NameInMap("ChapInUser")
    public String chapInUser;

    /**
     * <p>The storage allocation unit of the block volume. This is the minimum allocation unit of the block volume. For optimal storage efficiency, we recommend that you set this parameter to the same value as the storage allocation unit of your application. Unit: bytes. Valid values:</p>
     * <ul>
     * <li><p>8192</p>
     * </li>
     * <li><p>16384</p>
     * </li>
     * <li><p>32768</p>
     * </li>
     * <li><p>65536</p>
     * </li>
     * <li><p>131072</p>
     * </li>
     * </ul>
     * <p>Default value: 32768.</p>
     * <blockquote>
     * <p>This parameter does not take effect if recovery is enabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>32768</p>
     */
    @NameInMap("ChunkSize")
    public Integer chunkSize;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000dt67z4ijngqvh1***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The internal device name of the cache disk used by the block volume. You can obtain the name by calling the DescribeGatewayCaches operation.</p>
     * <blockquote>
     * <ul>
     * <li>If CacheMode is set to Cache, LocalFilePath is required.</li>
     * <li>If CacheMode is set to WriteThrough, this parameter does not take effect.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/dev/vdb</p>
     */
    @NameInMap("LocalFilePath")
    public String localFilePath;

    /**
     * <p>The name of the block volume. The name must be 1 to 32 characters in length, and can contain lowercase letters and digits. It must start with a lowercase letter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The name of the OSS bucket that corresponds to the block volume.</p>
     * <blockquote>
     * <p>Block volumes do not support OSS buckets with the back-to-origin feature.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bucketName</p>
     */
    @NameInMap("OssBucketName")
    public String ossBucketName;

    /**
     * <p>The ID of the region where the OSS bucket that corresponds to the block volume is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("OssBucketRegionId")
    public String ossBucketRegionId;

    /**
     * <p>Specifies whether to enable SSL access to the OSS bucket for the block volume.</p>
     * <p>Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("OssBucketSsl")
    public Boolean ossBucketSsl;

    /**
     * <p>The endpoint of the region where the OSS bucket that corresponds to the block volume is located.</p>
     * <blockquote>
     * <p>Endpoints are classified into internal endpoints and public endpoints. If the OSS bucket and the gateway are in the same region, we recommend that you use an internal endpoint, such as oss-cn-shanghai-internal.aliyuncs.com.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-shanghai-internal.aliyuncs.com</p>
     */
    @NameInMap("OssEndpoint")
    public String ossEndpoint;

    /**
     * <p>Specifies whether to enable recovery for the block volume. If recovery is enabled and the OSS bucket was previously used as cloud storage for a block volume, the gateway attempts to use the metadata set in the bucket to recover the block volume.</p>
     * <p>Default value: false. A new block volume is created by using the OSS bucket.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Recovery")
    public Boolean recovery;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The capacity of the block volume. Unit: GB. Valid values:</p>
     * <p>1 to 262144.</p>
     * <p>Default value: 100.</p>
     * <blockquote>
     * <p>This parameter does not take effect if recovery is enabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Size")
    public Long size;

    /**
     * <p>The protocol of the block volume. Valid value: iSCSI.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>iSCSI</p>
     */
    @NameInMap("VolumeProtocol")
    public String volumeProtocol;

    public static CreateGatewayBlockVolumeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayBlockVolumeRequest self = new CreateGatewayBlockVolumeRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayBlockVolumeRequest setCacheMode(String cacheMode) {
        this.cacheMode = cacheMode;
        return this;
    }
    public String getCacheMode() {
        return this.cacheMode;
    }

    public CreateGatewayBlockVolumeRequest setChapEnabled(Boolean chapEnabled) {
        this.chapEnabled = chapEnabled;
        return this;
    }
    public Boolean getChapEnabled() {
        return this.chapEnabled;
    }

    public CreateGatewayBlockVolumeRequest setChapInPassword(String chapInPassword) {
        this.chapInPassword = chapInPassword;
        return this;
    }
    public String getChapInPassword() {
        return this.chapInPassword;
    }

    public CreateGatewayBlockVolumeRequest setChapInUser(String chapInUser) {
        this.chapInUser = chapInUser;
        return this;
    }
    public String getChapInUser() {
        return this.chapInUser;
    }

    public CreateGatewayBlockVolumeRequest setChunkSize(Integer chunkSize) {
        this.chunkSize = chunkSize;
        return this;
    }
    public Integer getChunkSize() {
        return this.chunkSize;
    }

    public CreateGatewayBlockVolumeRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public CreateGatewayBlockVolumeRequest setLocalFilePath(String localFilePath) {
        this.localFilePath = localFilePath;
        return this;
    }
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    public CreateGatewayBlockVolumeRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateGatewayBlockVolumeRequest setOssBucketName(String ossBucketName) {
        this.ossBucketName = ossBucketName;
        return this;
    }
    public String getOssBucketName() {
        return this.ossBucketName;
    }

    public CreateGatewayBlockVolumeRequest setOssBucketRegionId(String ossBucketRegionId) {
        this.ossBucketRegionId = ossBucketRegionId;
        return this;
    }
    public String getOssBucketRegionId() {
        return this.ossBucketRegionId;
    }

    public CreateGatewayBlockVolumeRequest setOssBucketSsl(Boolean ossBucketSsl) {
        this.ossBucketSsl = ossBucketSsl;
        return this;
    }
    public Boolean getOssBucketSsl() {
        return this.ossBucketSsl;
    }

    public CreateGatewayBlockVolumeRequest setOssEndpoint(String ossEndpoint) {
        this.ossEndpoint = ossEndpoint;
        return this;
    }
    public String getOssEndpoint() {
        return this.ossEndpoint;
    }

    public CreateGatewayBlockVolumeRequest setRecovery(Boolean recovery) {
        this.recovery = recovery;
        return this;
    }
    public Boolean getRecovery() {
        return this.recovery;
    }

    public CreateGatewayBlockVolumeRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateGatewayBlockVolumeRequest setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

    public CreateGatewayBlockVolumeRequest setVolumeProtocol(String volumeProtocol) {
        this.volumeProtocol = volumeProtocol;
        return this;
    }
    public String getVolumeProtocol() {
        return this.volumeProtocol;
    }

}
