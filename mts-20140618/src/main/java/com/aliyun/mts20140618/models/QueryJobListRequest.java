// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class QueryJobListRequest extends TeaModel {
    /**
     * <p>The IDs of the transcoding jobs.</p>
     * <ul>
     * <li>You can specify up to 10 IDs at a time. Separate multiple IDs with commas (,).</li>
     * <li>You can obtain the IDs from <strong>Job Management</strong> in the <a href="https://mps.console.aliyun.com/overview">ApsaraVideo Media Processing console</a> or from the response parameters of the <a href="https://help.aliyun.com/document_detail/29226.html">Submit a transcoding job</a> operation.</li>
     * </ul>
     * <blockquote>
     * <p>If you do not specify this parameter, the <code>InvalidParameter</code> error code is returned.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>bb558c1cc25b45309aab5be44d19****,d1ce4d3efcb549419193f50f1fcd****</p>
     */
    @NameInMap("JobIds")
    public String jobIds;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static QueryJobListRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryJobListRequest self = new QueryJobListRequest();
        return TeaModel.build(map, self);
    }

    public QueryJobListRequest setJobIds(String jobIds) {
        this.jobIds = jobIds;
        return this;
    }
    public String getJobIds() {
        return this.jobIds;
    }

    public QueryJobListRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public QueryJobListRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryJobListRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public QueryJobListRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
