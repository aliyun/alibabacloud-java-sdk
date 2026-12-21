// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitStatusResponseBody extends TeaModel {
    /**
     * <p>The refresh status of each cognitive dimension.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;dimension&quot;:&quot;infrastructure&quot;,&quot;isStale&quot;:false,&quot;lastRefreshedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;lastRefreshFailedAt&quot;:null}]</p>
     */
    @NameInMap("dimensions")
    public java.util.List<GetEntityPortraitStatusResponseBodyDimensions> dimensions;

    /**
     * <p>The number of failed operations.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("failedOperations")
    public Integer failedOperations;

    /**
     * <p>Specifies whether a refresh failure alert exists.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("hasRefreshAlert")
    public Boolean hasRefreshAlert;

    /**
     * <p>Specifies whether the portrait template is ready.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("initialized")
    public Boolean initialized;

    /**
     * <p>The number of portraits with paused refresh.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("pausedMentalModels")
    public Integer pausedMentalModels;

    /**
     * <p>The number of updates pending consolidation.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("pendingConsolidation")
    public Integer pendingConsolidation;

    /**
     * <p>The number of pending operations.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("pendingOperations")
    public Integer pendingOperations;

    /**
     * <p>The number of documents.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("totalDocuments")
    public Integer totalDocuments;

    /**
     * <p>The number of fact nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("totalNodes")
    public Integer totalNodes;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetEntityPortraitStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitStatusResponseBody self = new GetEntityPortraitStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitStatusResponseBody setDimensions(java.util.List<GetEntityPortraitStatusResponseBodyDimensions> dimensions) {
        this.dimensions = dimensions;
        return this;
    }
    public java.util.List<GetEntityPortraitStatusResponseBodyDimensions> getDimensions() {
        return this.dimensions;
    }

    public GetEntityPortraitStatusResponseBody setFailedOperations(Integer failedOperations) {
        this.failedOperations = failedOperations;
        return this;
    }
    public Integer getFailedOperations() {
        return this.failedOperations;
    }

    public GetEntityPortraitStatusResponseBody setHasRefreshAlert(Boolean hasRefreshAlert) {
        this.hasRefreshAlert = hasRefreshAlert;
        return this;
    }
    public Boolean getHasRefreshAlert() {
        return this.hasRefreshAlert;
    }

    public GetEntityPortraitStatusResponseBody setInitialized(Boolean initialized) {
        this.initialized = initialized;
        return this;
    }
    public Boolean getInitialized() {
        return this.initialized;
    }

    public GetEntityPortraitStatusResponseBody setPausedMentalModels(Integer pausedMentalModels) {
        this.pausedMentalModels = pausedMentalModels;
        return this;
    }
    public Integer getPausedMentalModels() {
        return this.pausedMentalModels;
    }

    public GetEntityPortraitStatusResponseBody setPendingConsolidation(Integer pendingConsolidation) {
        this.pendingConsolidation = pendingConsolidation;
        return this;
    }
    public Integer getPendingConsolidation() {
        return this.pendingConsolidation;
    }

    public GetEntityPortraitStatusResponseBody setPendingOperations(Integer pendingOperations) {
        this.pendingOperations = pendingOperations;
        return this;
    }
    public Integer getPendingOperations() {
        return this.pendingOperations;
    }

    public GetEntityPortraitStatusResponseBody setTotalDocuments(Integer totalDocuments) {
        this.totalDocuments = totalDocuments;
        return this;
    }
    public Integer getTotalDocuments() {
        return this.totalDocuments;
    }

    public GetEntityPortraitStatusResponseBody setTotalNodes(Integer totalNodes) {
        this.totalNodes = totalNodes;
        return this;
    }
    public Integer getTotalNodes() {
        return this.totalNodes;
    }

    public GetEntityPortraitStatusResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class GetEntityPortraitStatusResponseBodyDimensions extends TeaModel {
        /**
         * <p>The dimension identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        @NameInMap("dimension")
        public String dimension;

        /**
         * <p>Specifies whether the portrait is stale.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("isStale")
        public Boolean isStale;

        /**
         * <p>The time of the last refresh failure. The value is null if there are no failure records.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastRefreshFailedAt")
        public String lastRefreshFailedAt;

        /**
         * <p>The time of the last refresh. The value is null if the portrait has not been refreshed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastRefreshedAt")
        public String lastRefreshedAt;

        public static GetEntityPortraitStatusResponseBodyDimensions build(java.util.Map<String, ?> map) throws Exception {
            GetEntityPortraitStatusResponseBodyDimensions self = new GetEntityPortraitStatusResponseBodyDimensions();
            return TeaModel.build(map, self);
        }

        public GetEntityPortraitStatusResponseBodyDimensions setDimension(String dimension) {
            this.dimension = dimension;
            return this;
        }
        public String getDimension() {
            return this.dimension;
        }

        public GetEntityPortraitStatusResponseBodyDimensions setIsStale(Boolean isStale) {
            this.isStale = isStale;
            return this;
        }
        public Boolean getIsStale() {
            return this.isStale;
        }

        public GetEntityPortraitStatusResponseBodyDimensions setLastRefreshFailedAt(String lastRefreshFailedAt) {
            this.lastRefreshFailedAt = lastRefreshFailedAt;
            return this;
        }
        public String getLastRefreshFailedAt() {
            return this.lastRefreshFailedAt;
        }

        public GetEntityPortraitStatusResponseBodyDimensions setLastRefreshedAt(String lastRefreshedAt) {
            this.lastRefreshedAt = lastRefreshedAt;
            return this;
        }
        public String getLastRefreshedAt() {
            return this.lastRefreshedAt;
        }

    }

}
