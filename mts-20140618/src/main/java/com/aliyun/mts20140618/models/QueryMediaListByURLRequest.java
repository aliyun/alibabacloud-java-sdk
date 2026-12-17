// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class QueryMediaListByURLRequest extends TeaModel {
    /**
     * <p>The URLs of the media files to be queried. You can log on to the MPS console, choose <strong>Media management</strong> &gt; <strong>Media list</strong> to find the media file to be queried, click <strong>Manage</strong> in the <strong>Actions</strong> column, and obtain the media file URL on the <strong>Obtain transcoding URL</strong> tab. Separate multiple URLs with commas (,). You can query up to 10 URLs at a time.</p>
     * <ul>
     * <li><p>The URL must comply with RFC 3986. It must be UTF-8 encoded, and reserved characters must be URL-encoded. For more information, see <a href="https://help.aliyun.com/document_detail/423796.html">URL encoding</a>. The URL cannot exceed 3,200 bytes in length.</p>
     * </li>
     * <li><p>Only OSS HTTP URLs are supported. CDN URLs and HTTPS URLs are not supported.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example-bucket-****.oss-cn-shanghai.aliyuncs.com/example.mp4">http://example-bucket-****.oss-cn-shanghai.aliyuncs.com/example.mp4</a></p>
     */
    @NameInMap("FileURLs")
    public String fileURLs;

    /**
     * <p>Specifies whether the response includes media information.
     * Valid values:</p>
     * <ul>
     * <li>true: Included.</li>
     * <li>false: Not included.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * <pre><code>&gt; To obtain detailed media information, set this parameter to true.
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeMediaInfo")
    public Boolean includeMediaInfo;

    /**
     * <p>Specifies whether the response includes playback information.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>true: Included.</li>
     * <li>false: Not included.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludePlayList")
    public Boolean includePlayList;

    /**
     * <p>Specifies whether the response includes snapshot information.
     * Valid values:</p>
     * <ul>
     * <li>true: Included.</li>
     * <li>false: Not included.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeSnapshotList")
    public Boolean includeSnapshotList;

    /**
     * <p>Specifies whether the response includes the summary list.
     * Valid values:</p>
     * <ul>
     * <li>true: Yes.</li>
     * <li>false: No.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeSummaryList")
    public Boolean includeSummaryList;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static QueryMediaListByURLRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryMediaListByURLRequest self = new QueryMediaListByURLRequest();
        return TeaModel.build(map, self);
    }

    public QueryMediaListByURLRequest setFileURLs(String fileURLs) {
        this.fileURLs = fileURLs;
        return this;
    }
    public String getFileURLs() {
        return this.fileURLs;
    }

    public QueryMediaListByURLRequest setIncludeMediaInfo(Boolean includeMediaInfo) {
        this.includeMediaInfo = includeMediaInfo;
        return this;
    }
    public Boolean getIncludeMediaInfo() {
        return this.includeMediaInfo;
    }

    public QueryMediaListByURLRequest setIncludePlayList(Boolean includePlayList) {
        this.includePlayList = includePlayList;
        return this;
    }
    public Boolean getIncludePlayList() {
        return this.includePlayList;
    }

    public QueryMediaListByURLRequest setIncludeSnapshotList(Boolean includeSnapshotList) {
        this.includeSnapshotList = includeSnapshotList;
        return this;
    }
    public Boolean getIncludeSnapshotList() {
        return this.includeSnapshotList;
    }

    public QueryMediaListByURLRequest setIncludeSummaryList(Boolean includeSummaryList) {
        this.includeSummaryList = includeSummaryList;
        return this;
    }
    public Boolean getIncludeSummaryList() {
        return this.includeSummaryList;
    }

    public QueryMediaListByURLRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public QueryMediaListByURLRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryMediaListByURLRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public QueryMediaListByURLRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
