// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class PublicSyncAndCreateImageScanTaskRequest extends TeaModel {
    /**
     * <p>The information about the image to be imported to the asset center. This parameter is in JSON format and contains the following fields:</p>
     * <ul>
     * <li><strong>RegistryType</strong>: The type of the image repository. Valid values:<ul>
     * <li>acr: ACR Enterprise Edition</li>
     * <li>defaultAcr: default ACR</li>
     * <li>acrInner: internal ACR</li>
     * <li>harbor: Harbor</li>
     * <li>quay: Quay</li>
     * <li>gitlab: GitLab</li>
     * <li>dockerhub: Docker Hub</li>
     * </ul>
     * </li>
     * <li><strong>RepoId</strong>: The ID of the image repository.</li>
     * <li><strong>InstanceId</strong>: The ID of the ACR image repository instance, which is the ID of the ACR Enterprise instance (in the cri-xxx format). The server uses this ID to invoke the ACR Enterprise Edition GetRepository operation to verify the image repository. If the verification failed, IllegalParameter (HTTP 400, error code -101) is returned. Numeric IDs of other image repository types cannot pass this verification.</li>
     * <li><strong>RepoNamespace</strong>: The namespace of the image repository.</li>
     * <li><strong>RegionId</strong>: The region ID of the image.</li>
     * <li><strong>RepoName</strong>: The name of the image repository.</li>
     * <li><strong>Digest</strong>: The summary of the image.</li>
     * <li><strong>Tag</strong>: The label of the image.</li>
     * <li><strong>CreateTime</strong>: The UNIX timestamp when the image was created. Unit: milliseconds.</li>
     * <li><strong>UpdateTime</strong>: The UNIX timestamp when the image was updated. Unit: milliseconds.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;registryType&quot;:&quot;acr&quot;,&quot;repoId&quot;:&quot;crr-red9kgqqi0fh75d5&quot;,&quot;instanceId&quot;:&quot;cri-1x2qtjd75ofqvfa8&quot;,&quot;repoNamespace&quot;:&quot;1125&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;repoName&quot;:&quot;script1&quot;,&quot;digest&quot;:&quot;b1064a5007786b6f82a50772858e8156bc1e5fbddb7dd20af6922761ad197fe4&quot;,&quot;tag&quot;:&quot;v0113-ver2&quot;,&quot;createTime&quot;:1641267666666,&quot;updateTime&quot;:1641267909090}]</p>
     */
    @NameInMap("Images")
    public String images;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The IP address of the access source.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.X.X</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    public static PublicSyncAndCreateImageScanTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        PublicSyncAndCreateImageScanTaskRequest self = new PublicSyncAndCreateImageScanTaskRequest();
        return TeaModel.build(map, self);
    }

    public PublicSyncAndCreateImageScanTaskRequest setImages(String images) {
        this.images = images;
        return this;
    }
    public String getImages() {
        return this.images;
    }

    public PublicSyncAndCreateImageScanTaskRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public PublicSyncAndCreateImageScanTaskRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

}
