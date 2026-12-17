// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class ListMediaWorkflowExecutionsRequest extends TeaModel {
    /**
     * <p>The OSS bucket of the input file specified for the media workflow. The URL must follow RFC 3986 (UTF-8 encoded and URL-encoded for reserved characters). For more information, see <a href="https://help.aliyun.com/document_detail/423796.html">URL encoding</a>.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example-****.cn-hangzhou.aliyuncs.com/test****.flv">http://example-****.cn-hangzhou.aliyuncs.com/test****.flv</a></p>
     */
    @NameInMap("InputFileURL")
    public String inputFileURL;

    /**
     * <p>The maximum number of media workflow execution instances to return. Valid values: <code>[1,100]</code>. Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaximumPageSize")
    public Long maximumPageSize;

    /**
     * <p>The ID of the media workflow for which you want to query execution instances. You can obtain the ID from the <strong>MPS console</strong> &gt; <strong>Workflow Management</strong> &gt; <strong>Workflow Settings</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>43b7335a4b1d4fe883670036affb****</p>
     */
    @NameInMap("MediaWorkflowId")
    public String mediaWorkflowId;

    /**
     * <p>The name of the media workflow. You can obtain the name from the <strong>MPS console</strong> &gt; <strong>Workflow Management</strong> &gt; <strong>Workflow Settings</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>example-mediaworkflow-****</p>
     */
    @NameInMap("MediaWorkflowName")
    public String mediaWorkflowName;

    /**
     * <p>The token used to return the next page. The token is a 32-bit UUID. When you request the first page, leave NextPageToken empty. When you request subsequent pages, pass the NextPageToken value returned from the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>39f8e0bc005e4f309379701645f4****</p>
     */
    @NameInMap("NextPageToken")
    public String nextPageToken;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static ListMediaWorkflowExecutionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMediaWorkflowExecutionsRequest self = new ListMediaWorkflowExecutionsRequest();
        return TeaModel.build(map, self);
    }

    public ListMediaWorkflowExecutionsRequest setInputFileURL(String inputFileURL) {
        this.inputFileURL = inputFileURL;
        return this;
    }
    public String getInputFileURL() {
        return this.inputFileURL;
    }

    public ListMediaWorkflowExecutionsRequest setMaximumPageSize(Long maximumPageSize) {
        this.maximumPageSize = maximumPageSize;
        return this;
    }
    public Long getMaximumPageSize() {
        return this.maximumPageSize;
    }

    public ListMediaWorkflowExecutionsRequest setMediaWorkflowId(String mediaWorkflowId) {
        this.mediaWorkflowId = mediaWorkflowId;
        return this;
    }
    public String getMediaWorkflowId() {
        return this.mediaWorkflowId;
    }

    public ListMediaWorkflowExecutionsRequest setMediaWorkflowName(String mediaWorkflowName) {
        this.mediaWorkflowName = mediaWorkflowName;
        return this;
    }
    public String getMediaWorkflowName() {
        return this.mediaWorkflowName;
    }

    public ListMediaWorkflowExecutionsRequest setNextPageToken(String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public ListMediaWorkflowExecutionsRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ListMediaWorkflowExecutionsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ListMediaWorkflowExecutionsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ListMediaWorkflowExecutionsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
