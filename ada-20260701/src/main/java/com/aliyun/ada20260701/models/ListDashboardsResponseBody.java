// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDashboardsResponseBody extends TeaModel {
    /**
     * <p>The list of metadata for accessible dashboards on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-dashboard&quot;,&quot;Title&quot;:&quot;Revenue Overview Dashboard&quot;,&quot;Description&quot;:&quot;Displays daily revenue and order trends for core channels.&quot;,&quot;LatestVersion&quot;:&quot;2&quot;,&quot;PublishedVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.2&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140300000}]</p>
     */
    @NameInMap("Dashboards")
    public java.util.List<ListDashboardsResponseBodyDashboards> dashboards;

    /**
     * <p>The actual maximum number of results per page applied in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The opaque pagination token required to query the next page. This field is empty or not returned when the last page is reached.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJrIjoiZGFzaGJvYXJkcyJ9.0123456789abcdef012345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identity of the request, used for tracing and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDashboardsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDashboardsResponseBody self = new ListDashboardsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDashboardsResponseBody setDashboards(java.util.List<ListDashboardsResponseBodyDashboards> dashboards) {
        this.dashboards = dashboards;
        return this;
    }
    public java.util.List<ListDashboardsResponseBodyDashboards> getDashboards() {
        return this.dashboards;
    }

    public ListDashboardsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDashboardsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDashboardsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDashboardsResponseBodyDashboards extends TeaModel {
        /**
         * <p>The unique identifier of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("DashboardId")
        public String dashboardId;

        /**
         * <p>The description of the dashboard. The length cannot exceed 2,000 characters. If not set, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays daily revenue and order trends for core channels</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The time when the dashboard was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140000000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The time when the dashboard was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140300000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The latest saved version number of the dashboard. It monotonically increases starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LatestVersion")
        public String latestVersion;

        /**
         * <p>The URL name of the dashboard. It must be unique within the same tenant and can contain only lowercase letters, digits, underscores, and hyphens. The length must be 1 to 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The permission level of the current caller for the dashboard. Valid values: <code>OWNER</code> (owner, including override rights for the primary account administrator), <code>EDIT</code> (editable), and <code>READ</code> (read-only).</p>
         * 
         * <strong>example:</strong>
         * <p>OWNER</p>
         */
        @NameInMap("Permission")
        public String permission;

        /**
         * <p>The currently published version number. This field is not returned if no version has been published.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PublishedVersion")
        public String publishedVersion;

        /**
         * <p>The concurrency control version number of the dashboard (opaque string). You must pass this value exactly as <code>ExpectedRevision</code> when performing subsequent write operations.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.2</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit enforced by the server). This field is not returned if the thumbnail has not been generated. In the list, <code>READ</code> permission only retrieves the thumbnail of the published version, while <code>OWNER</code> or <code>EDIT</code> permission prioritizes the latest version and falls back to the published version if the thumbnail is missing.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        /**
         * <p>The display title of the dashboard. The length must be 1 to 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue Overview Dashboard</p>
         */
        @NameInMap("Title")
        public String title;

        public static ListDashboardsResponseBodyDashboards build(java.util.Map<String, ?> map) throws Exception {
            ListDashboardsResponseBodyDashboards self = new ListDashboardsResponseBodyDashboards();
            return TeaModel.build(map, self);
        }

        public ListDashboardsResponseBodyDashboards setDashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }
        public String getDashboardId() {
            return this.dashboardId;
        }

        public ListDashboardsResponseBodyDashboards setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListDashboardsResponseBodyDashboards setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public ListDashboardsResponseBodyDashboards setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public ListDashboardsResponseBodyDashboards setLatestVersion(String latestVersion) {
            this.latestVersion = latestVersion;
            return this;
        }
        public String getLatestVersion() {
            return this.latestVersion;
        }

        public ListDashboardsResponseBodyDashboards setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDashboardsResponseBodyDashboards setPermission(String permission) {
            this.permission = permission;
            return this;
        }
        public String getPermission() {
            return this.permission;
        }

        public ListDashboardsResponseBodyDashboards setPublishedVersion(String publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public String getPublishedVersion() {
            return this.publishedVersion;
        }

        public ListDashboardsResponseBodyDashboards setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public ListDashboardsResponseBodyDashboards setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public ListDashboardsResponseBodyDashboards setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
