// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardResponseBody extends TeaModel {
    /**
     * <p>The metadata object of the created dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DashboardId&quot;:&quot;dash_0123456789abcdef0123456789abcdef&quot;,&quot;Name&quot;:&quot;revenue-dashboard&quot;,&quot;Title&quot;:&quot;Revenue overview dashboard&quot;,&quot;Description&quot;:&quot;Displays the daily revenue and order trends of core channels.&quot;,&quot;LatestVersion&quot;:&quot;1&quot;,&quot;Permission&quot;:&quot;OWNER&quot;,&quot;Revision&quot;:&quot;dash_0123456789abcdef0123456789abcdef.1&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;GmtModified&quot;:1795140000000}</p>
     */
    @NameInMap("Dashboard")
    public CreateDashboardResponseBodyDashboard dashboard;

    /**
     * <p>The unique identity of the request, which is used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The initial version number generated for the newly created dashboard, which is usually <code>1</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Version")
    public String version;

    public static CreateDashboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardResponseBody self = new CreateDashboardResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDashboardResponseBody setDashboard(CreateDashboardResponseBodyDashboard dashboard) {
        this.dashboard = dashboard;
        return this;
    }
    public CreateDashboardResponseBodyDashboard getDashboard() {
        return this.dashboard;
    }

    public CreateDashboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateDashboardResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class CreateDashboardResponseBodyDashboard extends TeaModel {
        /**
         * <p>The unique identifier of the dashboard.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("DashboardId")
        public String dashboardId;

        /**
         * <p>The description of the dashboard, which can be up to 2,000 characters in length. If not set, it is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Displays the daily revenue and order trends of core channels</p>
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
         * <p>The latest saved version number of the dashboard, which monotonically increases starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LatestVersion")
        public String latestVersion;

        /**
         * <p>The URL name of the dashboard, which is unique within the same tenant. It contains only lowercase letters, digits, underscores, and hyphens, and is 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>revenue-dashboard</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The permission level of the current caller for the dashboard. Valid values: <code>OWNER</code> (owner, including the override permission of the Alibaba Cloud account administrator), <code>EDIT</code> (editable), and <code>READ</code> (read-only).</p>
         * 
         * <strong>example:</strong>
         * <p>OWNER</p>
         */
        @NameInMap("Permission")
        public String permission;

        /**
         * <p>The currently published version number. This field is not returned if the dashboard has not been published.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PublishedVersion")
        public String publishedVersion;

        /**
         * <p>The concurrency control version number of the dashboard, which is an opaque string. You must pass it as is for <code>ExpectedRevision</code> when performing subsequent write operations.</p>
         * 
         * <strong>example:</strong>
         * <p>dash_0123456789abcdef0123456789abcdef.2</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>The display title of the dashboard, which is 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Revenue overview dashboard</p>
         */
        @NameInMap("Title")
        public String title;

        public static CreateDashboardResponseBodyDashboard build(java.util.Map<String, ?> map) throws Exception {
            CreateDashboardResponseBodyDashboard self = new CreateDashboardResponseBodyDashboard();
            return TeaModel.build(map, self);
        }

        public CreateDashboardResponseBodyDashboard setDashboardId(String dashboardId) {
            this.dashboardId = dashboardId;
            return this;
        }
        public String getDashboardId() {
            return this.dashboardId;
        }

        public CreateDashboardResponseBodyDashboard setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateDashboardResponseBodyDashboard setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public CreateDashboardResponseBodyDashboard setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public CreateDashboardResponseBodyDashboard setLatestVersion(String latestVersion) {
            this.latestVersion = latestVersion;
            return this;
        }
        public String getLatestVersion() {
            return this.latestVersion;
        }

        public CreateDashboardResponseBodyDashboard setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateDashboardResponseBodyDashboard setPermission(String permission) {
            this.permission = permission;
            return this;
        }
        public String getPermission() {
            return this.permission;
        }

        public CreateDashboardResponseBodyDashboard setPublishedVersion(String publishedVersion) {
            this.publishedVersion = publishedVersion;
            return this;
        }
        public String getPublishedVersion() {
            return this.publishedVersion;
        }

        public CreateDashboardResponseBodyDashboard setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public CreateDashboardResponseBodyDashboard setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
