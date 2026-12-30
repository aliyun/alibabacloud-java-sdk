// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpdateDashboardResponseBody extends TeaModel {
    /**
     * <p>The dashboard metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-overview&quot;,&quot;Title&quot;:&quot;Revenue Overview Dashboard (Quarterly)&quot;,&quot;Description&quot;:&quot;Displays quarterly revenue and year-over-year changes by region.&quot;,&quot;LatestVersion&quot;:&quot;2&quot;,&quot;PublishedVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.3&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140600000}</p>
     */
    @NameInMap("Dashboard")
    public UpdateDashboardResponseBodyDashboard dashboard;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The updated concurrency control version number.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.3</p>
     */
    @NameInMap("Revision")
    public String revision;

    /**
     * <p>The new version number.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("Version")
    public String version;

    public static UpdateDashboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateDashboardResponseBody self = new UpdateDashboardResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateDashboardResponseBody setDashboard(UpdateDashboardResponseBodyDashboard dashboard) {
        this.dashboard = dashboard;
        return this;
    }
    public UpdateDashboardResponseBodyDashboard getDashboard() {
        return this.dashboard;
    }

    public UpdateDashboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateDashboardResponseBody setRevision(String revision) {
        this.revision = revision;
        return this;
    }
    public String getRevision() {
        return this.revision;
    }

    public UpdateDashboardResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class UpdateDashboardResponseBodyDashboard extends TeaModel {
        /**
         * <p>The ID of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("DashboardId")
        public String dashboardId;

        /**
         * <p>The dashboard description.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays daily revenue and order trends for core channels</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140000000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The last modified time.</p>
         * 
         * <strong>example:</strong>
         * <p>1795140300000</p>
         */
        @NameInMap("GmtModified")
        public Long gmtModified;

        /**
         * <p>The latest version number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LatestVersion")
        public String latestVersion;

        /**
         * <p>The URL name.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The current permission.</p>
         * 
         * <strong>example:</strong>
         * <p>OWNER</p>
         */
        @NameInMap("Permission")
        public String permission;

        /**
         * <p>The published version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PublishedVersion")
        public String publishedVersion;

        /**
         * <p>The concurrency control version number.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.2</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>The temporary signed access URL for the dashboard thumbnail (WebP image, recommended size 1200×630, no pixel size limit enforced by the server). Not returned if no thumbnail has been generated. In common metadata and list queries: <code>READ</code> only reads the published version; <code>OWNER</code> and <code>EDIT</code> prioritize reading the latest version and fall back to the published version if the image is missing. In <code>GetDashboard(IncludeContent=true)</code> with a specified <code>DashboardVersion</code>, only the target snapshot is signed (no fallback if the image is missing, and <code>READ</code> can only read the published version). In <code>UpdateDashboard</code>, the response for binding a thumbnail directly signs the thumbnail bound in this request.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/snapshot-thumbnail/demo.webp</a></p>
         */
        @NameInMap("ThumbnailUrl")
        public String thumbnailUrl;

        /**
         * <p>The display title.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue Overview Dashboard</p>
         */
        @NameInMap("Title")
        public String title;

        public static UpdateDashboardResponseBodyDashboard build(java.util.Map<String, ?> map) throws Exception {
            UpdateDashboardResponseBodyDashboard self = new UpdateDashboardResponseBodyDashboard();
            return TeaModel.build(map, self);
        }

        public UpdateDashboardResponseBodyDashboard setDashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }
        public String getDashboardId() {
            return this.dashboardId;
        }

        public UpdateDashboardResponseBodyDashboard setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateDashboardResponseBodyDashboard setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public UpdateDashboardResponseBodyDashboard setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public UpdateDashboardResponseBodyDashboard setLatestVersion(String latestVersion) {
            this.latestVersion = latestVersion;
            return this;
        }
        public String getLatestVersion() {
            return this.latestVersion;
        }

        public UpdateDashboardResponseBodyDashboard setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateDashboardResponseBodyDashboard setPermission(String permission) {
            this.permission = permission;
            return this;
        }
        public String getPermission() {
            return this.permission;
        }

        public UpdateDashboardResponseBodyDashboard setPublishedVersion(String publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public String getPublishedVersion() {
            return this.publishedVersion;
        }

        public UpdateDashboardResponseBodyDashboard setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public UpdateDashboardResponseBodyDashboard setThumbnailUrl(String thumbnailUrl) {
            this.thumbnailUrl = thumbnailUrl;
            return this;
        }
        public String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public UpdateDashboardResponseBodyDashboard setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
