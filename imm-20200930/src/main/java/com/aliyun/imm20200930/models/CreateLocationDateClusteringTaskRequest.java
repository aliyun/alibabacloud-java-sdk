// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateLocationDateClusteringTaskRequest extends TeaModel {
    /**
     * <p>The name of the dataset. For more information about how to obtain the dataset name, see <a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-dataset</p>
     */
    @NameInMap("DatasetName")
    public String datasetName;

    /**
     * <p>The date clustering settings.</p>
     * <blockquote>
     * <p>Notice: Adjusting these settings also affects existing spatiotemporal clusters in your dataset.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("DateOptions")
    public CreateLocationDateClusteringTaskRequestDateOptions dateOptions;

    /**
     * <p>The location clustering settings.</p>
     * <blockquote>
     * <p>Notice: Adjusting these settings also affects existing spatiotemporal clusters in your dataset.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("LocationOptions")
    public CreateLocationDateClusteringTaskRequestLocationOptions locationOptions;

    /**
     * <p>The message notification configuration. For more information, see Notification. For more information about the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>.</p>
     */
    @NameInMap("Notification")
    public Notification notification;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The custom tags used to search for and filter asynchronous tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;User&quot;: &quot;Jane&quot;
     * }</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, ?> tags;

    /**
     * <p>The custom user information. This information is returned in asynchronous message notifications to help you associate and process message notifications in your system. The maximum length is 2,048 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>test-data</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static CreateLocationDateClusteringTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLocationDateClusteringTaskRequest self = new CreateLocationDateClusteringTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateLocationDateClusteringTaskRequest setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }
    public String getDatasetName() {
        return this.datasetName;
    }

    public CreateLocationDateClusteringTaskRequest setDateOptions(CreateLocationDateClusteringTaskRequestDateOptions dateOptions) {
        this.dateOptions = dateOptions;
        return this;
    }
    public CreateLocationDateClusteringTaskRequestDateOptions getDateOptions() {
        return this.dateOptions;
    }

    public CreateLocationDateClusteringTaskRequest setLocationOptions(CreateLocationDateClusteringTaskRequestLocationOptions locationOptions) {
        this.locationOptions = locationOptions;
        return this;
    }
    public CreateLocationDateClusteringTaskRequestLocationOptions getLocationOptions() {
        return this.locationOptions;
    }

    public CreateLocationDateClusteringTaskRequest setNotification(Notification notification) {
        this.notification = notification;
        return this;
    }
    public Notification getNotification() {
        return this.notification;
    }

    public CreateLocationDateClusteringTaskRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateLocationDateClusteringTaskRequest setTags(java.util.Map<String, ?> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public CreateLocationDateClusteringTaskRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

    public static class CreateLocationDateClusteringTaskRequestDateOptions extends TeaModel {
        /**
         * <p>The maximum allowed interval in days within a single spatiotemporal cluster. Valid values: 0 to 99999.</p>
         * <p>For example, a user has photos taken on March 4 to 5 and March 7, but no photos on March 6. If you assume that March 4 to 7 should belong to the same trip, set this field to 1. This allows a 1-day gap such as March 6 to be classified into the same spatiotemporal cluster.</p>
         * <p>Recommended values: 0 to 3.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("GapDays")
        public Long gapDays;

        /**
         * <p>The maximum number of days contained in a single spatiotemporal cluster. Valid values: 1 to 99999. Clusters with more days than this value are not detected or stored.</p>
         * <p>For example, if a user takes photos in a place for more than 15 consecutive days, the place is likely a residence rather than a travel destination. If you do not want this period and location to be included in the spatiotemporal clusters, set this parameter to 15.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("MaxDays")
        public Long maxDays;

        /**
         * <p>The minimum number of days contained in a single spatiotemporal cluster. Valid values: 1 to 99999. Clusters with fewer days than this value are not detected or stored.</p>
         * <p>For example, if you do not want the generated clusters to include one-day trips, set this parameter to 2.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MinDays")
        public Long minDays;

        public static CreateLocationDateClusteringTaskRequestDateOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateLocationDateClusteringTaskRequestDateOptions self = new CreateLocationDateClusteringTaskRequestDateOptions();
            return TeaModel.build(map, self);
        }

        public CreateLocationDateClusteringTaskRequestDateOptions setGapDays(Long gapDays) {
            this.gapDays = gapDays;
            return this;
        }
        public Long getGapDays() {
            return this.gapDays;
        }

        public CreateLocationDateClusteringTaskRequestDateOptions setMaxDays(Long maxDays) {
            this.maxDays = maxDays;
            return this;
        }
        public Long getMaxDays() {
            return this.maxDays;
        }

        public CreateLocationDateClusteringTaskRequestDateOptions setMinDays(Long minDays) {
            this.minDays = minDays;
            return this;
        }
        public Long getMinDays() {
            return this.minDays;
        }

    }

    public static class CreateLocationDateClusteringTaskRequestLocationOptions extends TeaModel {
        /**
         * <p>The list of administrative levels for clustering. Multiple values are supported.</p>
         * <p>For example, a user uploads photos taken in Hangzhou from March 3 to March 5 and photos taken in Jiaxing from March 6 to March 8. If this parameter is set to <code>[&quot;city&quot;, &quot;province&quot;]</code>, the generated spatiotemporal clusters include:</p>
         * <ul>
         * <li>March 3 to March 5, Hangzhou</li>
         * <li>March 6 to March 8, Jiaxing</li>
         * <li>March 3 to March 8, Zhejiang</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        @NameInMap("LocationDateClusterLevels")
        public java.util.List<String> locationDateClusterLevels;

        public static CreateLocationDateClusteringTaskRequestLocationOptions build(java.util.Map<String, ?> map) throws Exception {
            CreateLocationDateClusteringTaskRequestLocationOptions self = new CreateLocationDateClusteringTaskRequestLocationOptions();
            return TeaModel.build(map, self);
        }

        public CreateLocationDateClusteringTaskRequestLocationOptions setLocationDateClusterLevels(java.util.List<String> locationDateClusterLevels) {
            this.locationDateClusterLevels = locationDateClusterLevels;
            return this;
        }
        public java.util.List<String> getLocationDateClusterLevels() {
            return this.locationDateClusterLevels;
        }

    }

}
