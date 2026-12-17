// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class QuerySnapshotJobListRequest extends TeaModel {
    /**
     * <p>The latest time when the snapshot job was created.</p>
     * <ul>
     * <li>Specify the time in the ISO 8601 standard. The time must be in UTC.</li>
     * <li>Format: YYYY-MM-DDThh:mm:ssZ.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2014-01-12T12:00:00Z</p>
     */
    @NameInMap("EndOfJobCreatedTimeRange")
    public String endOfJobCreatedTimeRange;

    /**
     * <p>The maximum number of entries to return on each page in a paging query.</p>
     * <ul>
     * <li>Valid values: <strong>[1,300]</strong>.</li>
     * <li>Default value: <strong>30</strong>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("MaximumPageSize")
    public Long maximumPageSize;

    /**
     * <p>The token for the next page, which is a 32-character UUID.</p>
     * <ul>
     * <li>If the query results exceed one page, the NextPageToken parameter is returned and updated for each query. Use the returned token in the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cc6cbef8e8d5481ca536f5d2a466****</p>
     */
    @NameInMap("NextPageToken")
    public String nextPageToken;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the MPS queue. For more information, see <a href="https://help.aliyun.com/document_detail/29197.html">Terms</a>.</p>
     * <ul>
     * <li>Valid values: You can query and create MPS queues from the <a href="https://mps.console.aliyun.com/overview">MPS console</a> by choosing <strong>Global Settings</strong> &gt; <strong>Pipelines</strong>.</li>
     * <li>If you require asynchronous notifications, bind an MNS message to the MPS queue. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Receive message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/apsaravideo-for-media-processing/latest/receive-message-notifications">Receive message notifications</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>b11c171cced04565b1f38f1ecc39****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The list of snapshot job IDs.</p>
     * <ul>
     * <li>You can query up to <strong>10</strong> snapshot jobs at a time. Separate multiple IDs with commas (,). </li>
     * <li>You can obtain the IDs from the <a href="https://mps.console.aliyun.com/overview">MPS console</a> by choosing <strong>Job Management</strong> &gt; <strong>Snapshots</strong>, or from the response parameters of the <a href="https://help.aliyun.com/document_detail/602857.html">Submit a snapshot job</a> operation.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>72dfa5e679ab4be9a3ed9974c736****</p>
     */
    @NameInMap("SnapshotJobIds")
    public String snapshotJobIds;

    /**
     * <p>The earliest time when the snapshot job was created.</p>
     * <ul>
     * <li>Specify the time in the ISO 8601 standard. The time must be in UTC.</li>
     * <li>Format: YYYY-MM-DDThh:mm:ssZ.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2014-01-10T12:00:00Z</p>
     */
    @NameInMap("StartOfJobCreatedTimeRange")
    public String startOfJobCreatedTimeRange;

    /**
     * <p>The snapshot status to query. Valid values:</p>
     * <ul>
     * <li><strong>Submitted</strong>: submitted</li>
     * <li><strong>Snapshoting</strong>: in progress</li>
     * <li><strong>Success</strong>: successful</li>
     * <li><strong>Fail</strong>: failed</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Snapshoting</p>
     */
    @NameInMap("State")
    public String state;

    public static QuerySnapshotJobListRequest build(java.util.Map<String, ?> map) throws Exception {
        QuerySnapshotJobListRequest self = new QuerySnapshotJobListRequest();
        return TeaModel.build(map, self);
    }

    public QuerySnapshotJobListRequest setEndOfJobCreatedTimeRange(String endOfJobCreatedTimeRange) {
        this.endOfJobCreatedTimeRange = endOfJobCreatedTimeRange;
        return this;
    }
    public String getEndOfJobCreatedTimeRange() {
        return this.endOfJobCreatedTimeRange;
    }

    public QuerySnapshotJobListRequest setMaximumPageSize(Long maximumPageSize) {
        this.maximumPageSize = maximumPageSize;
        return this;
    }
    public Long getMaximumPageSize() {
        return this.maximumPageSize;
    }

    public QuerySnapshotJobListRequest setNextPageToken(String nextPageToken) {
        this.nextPageToken = nextPageToken;
        return this;
    }
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    public QuerySnapshotJobListRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public QuerySnapshotJobListRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QuerySnapshotJobListRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public QuerySnapshotJobListRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public QuerySnapshotJobListRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public QuerySnapshotJobListRequest setSnapshotJobIds(String snapshotJobIds) {
        this.snapshotJobIds = snapshotJobIds;
        return this;
    }
    public String getSnapshotJobIds() {
        return this.snapshotJobIds;
    }

    public QuerySnapshotJobListRequest setStartOfJobCreatedTimeRange(String startOfJobCreatedTimeRange) {
        this.startOfJobCreatedTimeRange = startOfJobCreatedTimeRange;
        return this;
    }
    public String getStartOfJobCreatedTimeRange() {
        return this.startOfJobCreatedTimeRange;
    }

    public QuerySnapshotJobListRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
