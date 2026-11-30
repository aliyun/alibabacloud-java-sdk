// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sandbox20260820.models;

import com.aliyun.tea.*;

public class ListSnapshotsRequest extends TeaModel {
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
    public java.util.List<ListSnapshotsRequestResourceTags> resourceTags;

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

    public static ListSnapshotsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSnapshotsRequest self = new ListSnapshotsRequest();
        return TeaModel.build(map, self);
    }

    public ListSnapshotsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSnapshotsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListSnapshotsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSnapshotsRequest setResourceGroupID(String resourceGroupID) {
        this.resourceGroupID = resourceGroupID;
        return this;
    }
    public String getResourceGroupID() {
        return this.resourceGroupID;
    }

    public ListSnapshotsRequest setResourceTags(java.util.List<ListSnapshotsRequestResourceTags> resourceTags) {
        this.resourceTags = resourceTags;
        return this;
    }
    public java.util.List<ListSnapshotsRequestResourceTags> getResourceTags() {
        return this.resourceTags;
    }

    public ListSnapshotsRequest setSandboxID(String sandboxID) {
        this.sandboxID = sandboxID;
        return this;
    }
    public String getSandboxID() {
        return this.sandboxID;
    }

    public ListSnapshotsRequest setTeamID(String teamID) {
        this.teamID = teamID;
        return this;
    }
    public String getTeamID() {
        return this.teamID;
    }

    public static class ListSnapshotsRequestResourceTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>env</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        @NameInMap("value")
        public String value;

        public static ListSnapshotsRequestResourceTags build(java.util.Map<String, ?> map) throws Exception {
            ListSnapshotsRequestResourceTags self = new ListSnapshotsRequestResourceTags();
            return TeaModel.build(map, self);
        }

        public ListSnapshotsRequestResourceTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListSnapshotsRequestResourceTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
