// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sandbox20260820.models;

import com.aliyun.tea.*;

public class ListSnapshotsShrinkRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return per page. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The snapshot name filter. The matching rules are the same as the name parameter of the E2B list API, which is applied as a post-query filter.</p>
     * 
     * <strong>example:</strong>
     * <p>deps-ready</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination cursor. Omit this parameter for the first query. For subsequent queries, use the nextToken returned from the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAV3MpHK1AP0oL2eJ2pK6</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The resource group ID. This parameter is active only when teamID is also specified. It performs an exact match on the resource group projection written during creation.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmzabcdefg</p>
     */
    @NameInMap("resourceGroupID")
    public String resourceGroupID;

    /**
     * <p>The resource tag filter conditions. Pass a single JSON array string to match user tag keys and values.</p>
     */
    @NameInMap("resourceTags")
    public String resourceTagsShrink;

    /**
     * <p>The source sandbox ID. Performs an exact match on the source sandbox from which the snapshot was created.</p>
     * 
     * <strong>example:</strong>
     * <p>sbx-0123456789abcdef</p>
     */
    @NameInMap("sandboxID")
    public String sandboxID;

    /**
     * <p>The team ID. If specified, only snapshots under this team are returned. If omitted, snapshots are listed within the account scope.</p>
     * 
     * <strong>example:</strong>
     * <p>team-0123456789abcdef</p>
     */
    @NameInMap("teamID")
    public String teamID;

    public static ListSnapshotsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSnapshotsShrinkRequest self = new ListSnapshotsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListSnapshotsShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSnapshotsShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListSnapshotsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSnapshotsShrinkRequest setResourceGroupID(String resourceGroupID) {
        this.resourceGroupID = resourceGroupID;
        return this;
    }
    public String getResourceGroupID() {
        return this.resourceGroupID;
    }

    public ListSnapshotsShrinkRequest setResourceTagsShrink(String resourceTagsShrink) {
        this.resourceTagsShrink = resourceTagsShrink;
        return this;
    }
    public String getResourceTagsShrink() {
        return this.resourceTagsShrink;
    }

    public ListSnapshotsShrinkRequest setSandboxID(String sandboxID) {
        this.sandboxID = sandboxID;
        return this;
    }
    public String getSandboxID() {
        return this.sandboxID;
    }

    public ListSnapshotsShrinkRequest setTeamID(String teamID) {
        this.teamID = teamID;
        return this;
    }
    public String getTeamID() {
        return this.teamID;
    }

}
