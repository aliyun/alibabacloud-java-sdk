// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class GetSaasDataUnitUsageResponseBody extends TeaModel {
    /**
     * <p>The usage distribution. The items are sorted in descending order of DataUnit. Items with unknown amounts are placed at the end. Items with the same value are sorted in ascending order of scenario code, project ID, and name. The items are grouped by scenario and project ID. If the project ID is missing but the name is present, the items are grouped by name. Records with both missing are considered unassociated projects. The sum of all items in the complete result equals the summary. Missing or blank log scenarios are classified as other. Scenarios with values but no configured mapping retain the original values as codes and display names, and are normally included in the total. If there are no records for other, no empty row is created.</p>
     */
    @NameInMap("Distribution")
    public java.util.List<GetSaasDataUnitUsageResponseBodyDistribution> distribution;

    /**
     * <p>The actual end time of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-20T02:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>mock_req_success</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The SaaS service ID.</p>
     * 
     * <strong>example:</strong>
     * <p>agdb-example</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    /**
     * <p>The actual start time of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-20T00:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The usage summary.</p>
     */
    @NameInMap("Summary")
    public GetSaasDataUnitUsageResponseBodySummary summary;

    /**
     * <p>The time trend. The items are sorted in ascending order of the UTC bucket start time. For a complete query, zero buckets are filled. If the amount is unknown, the value is null and is not replaced with zero.</p>
     */
    @NameInMap("TimeSeries")
    public java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeries> timeSeries;

    /**
     * <p>The product notices.</p>
     */
    @NameInMap("Warnings")
    public java.util.List<GetSaasDataUnitUsageResponseBodyWarnings> warnings;

    public static GetSaasDataUnitUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSaasDataUnitUsageResponseBody self = new GetSaasDataUnitUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSaasDataUnitUsageResponseBody setDistribution(java.util.List<GetSaasDataUnitUsageResponseBodyDistribution> distribution) {
        this.distribution = distribution;
        return this;
    }
    public java.util.List<GetSaasDataUnitUsageResponseBodyDistribution> getDistribution() {
        return this.distribution;
    }

    public GetSaasDataUnitUsageResponseBody setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetSaasDataUnitUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSaasDataUnitUsageResponseBody setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public GetSaasDataUnitUsageResponseBody setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetSaasDataUnitUsageResponseBody setSummary(GetSaasDataUnitUsageResponseBodySummary summary) {
        this.summary = summary;
        return this;
    }
    public GetSaasDataUnitUsageResponseBodySummary getSummary() {
        return this.summary;
    }

    public GetSaasDataUnitUsageResponseBody setTimeSeries(java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeries> timeSeries) {
        this.timeSeries = timeSeries;
        return this;
    }
    public java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeries> getTimeSeries() {
        return this.timeSeries;
    }

    public GetSaasDataUnitUsageResponseBody setWarnings(java.util.List<GetSaasDataUnitUsageResponseBodyWarnings> warnings) {
        this.warnings = warnings;
        return this;
    }
    public java.util.List<GetSaasDataUnitUsageResponseBodyWarnings> getWarnings() {
        return this.warnings;
    }

    public static class GetSaasDataUnitUsageResponseBodyDistribution extends TeaModel {
        /**
         * <p>The exact non-negative decimal string. Floating-point or exponential formats are not used. If the amount is incomplete, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2.82</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("DataUnit")
        public String dataUnit;

        /**
         * <p>The project attribution at the time of the call. If missing, the value is null, which does not affect the total amount.</p>
         * 
         * <strong>example:</strong>
         * <p>project-1</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("ProjectId")
        public String projectId;

        /**
         * <p>The project name. For the same scenario and project ID, the latest non-empty name snapshot within the query range is used. If multiple snapshots exist in the same second, the one with the maximum lexicographical value is used. If missing, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>Scenario remake</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The usage scenario code.</p>
         * 
         * <strong>example:</strong>
         * <p>drama_game_oneshot</p>
         */
        @NameInMap("UsageScene")
        public String usageScene;

        /**
         * <p>The display name of the usage scenario. This field is supplemented by a dictionary that maps original Meta values to Chinese names, and is not an SLS field. UsageScene always retains the original log value. If no Chinese name is available, the original value is used as the name. Blank values are classified as other. Different codes with the same Chinese name are not merged.</p>
         * 
         * <strong>example:</strong>
         * <p>游戏生成</p>
         */
        @NameInMap("UsageSceneName")
        public String usageSceneName;

        public static GetSaasDataUnitUsageResponseBodyDistribution build(java.util.Map<String, ?> map) throws Exception {
            GetSaasDataUnitUsageResponseBodyDistribution self = new GetSaasDataUnitUsageResponseBodyDistribution();
            return TeaModel.build(map, self);
        }

        public GetSaasDataUnitUsageResponseBodyDistribution setDataUnit(String dataUnit) {
            this.dataUnit = dataUnit;
            return this;
        }
        public String getDataUnit() {
            return this.dataUnit;
        }

        public GetSaasDataUnitUsageResponseBodyDistribution setProjectId(String projectId) {
            this.projectId = projectId;
            return this;
        }
        public String getProjectId() {
            return this.projectId;
        }

        public GetSaasDataUnitUsageResponseBodyDistribution setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetSaasDataUnitUsageResponseBodyDistribution setUsageScene(String usageScene) {
            this.usageScene = usageScene;
            return this;
        }
        public String getUsageScene() {
            return this.usageScene;
        }

        public GetSaasDataUnitUsageResponseBodyDistribution setUsageSceneName(String usageSceneName) {
            this.usageSceneName = usageSceneName;
            return this;
        }
        public String getUsageSceneName() {
            return this.usageSceneName;
        }

    }

    public static class GetSaasDataUnitUsageResponseBodySummary extends TeaModel {
        /**
         * <p>The exact non-negative decimal string. Floating-point or exponential formats are not used. If the amount is incomplete, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2.82</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("DataUnit")
        public String dataUnit;

        public static GetSaasDataUnitUsageResponseBodySummary build(java.util.Map<String, ?> map) throws Exception {
            GetSaasDataUnitUsageResponseBodySummary self = new GetSaasDataUnitUsageResponseBodySummary();
            return TeaModel.build(map, self);
        }

        public GetSaasDataUnitUsageResponseBodySummary setDataUnit(String dataUnit) {
            this.dataUnit = dataUnit;
            return this;
        }
        public String getDataUnit() {
            return this.dataUnit;
        }

    }

    public static class GetSaasDataUnitUsageResponseBodyTimeSeriesScenes extends TeaModel {
        /**
         * <p>The exact non-negative decimal string. Floating-point or exponential formats are not used. If the amount is incomplete, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2.82</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("DataUnit")
        public String dataUnit;

        /**
         * <p>The project attribution at the time of the call. If missing, the value is null, which does not affect the total amount.</p>
         * 
         * <strong>example:</strong>
         * <p>project-1</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("ProjectId")
        public String projectId;

        /**
         * <p>The project name. For the same scenario and project ID, the latest non-empty name snapshot within the query range is used. If multiple snapshots exist in the same second, the one with the maximum lexicographical value is used. If missing, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>Scenario remake</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The usage scenario code.</p>
         * 
         * <strong>example:</strong>
         * <p>game_translation</p>
         */
        @NameInMap("UsageScene")
        public String usageScene;

        public static GetSaasDataUnitUsageResponseBodyTimeSeriesScenes build(java.util.Map<String, ?> map) throws Exception {
            GetSaasDataUnitUsageResponseBodyTimeSeriesScenes self = new GetSaasDataUnitUsageResponseBodyTimeSeriesScenes();
            return TeaModel.build(map, self);
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeriesScenes setDataUnit(String dataUnit) {
            this.dataUnit = dataUnit;
            return this;
        }
        public String getDataUnit() {
            return this.dataUnit;
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeriesScenes setProjectId(String projectId) {
            this.projectId = projectId;
            return this;
        }
        public String getProjectId() {
            return this.projectId;
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeriesScenes setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeriesScenes setUsageScene(String usageScene) {
            this.usageScene = usageScene;
            return this;
        }
        public String getUsageScene() {
            return this.usageScene;
        }

    }

    public static class GetSaasDataUnitUsageResponseBodyTimeSeries extends TeaModel {
        /**
         * <p>The exact non-negative decimal string. Floating-point or exponential formats are not used. If the amount is incomplete, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>2.82</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("DataUnit")
        public String dataUnit;

        /**
         * <p>The scenario usage within the bucket.</p>
         */
        @NameInMap("Scenes")
        public java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeriesScenes> scenes;

        /**
         * <p>The start time of the UTC bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-20T00:00:00Z</p>
         */
        @NameInMap("Time")
        public String time;

        public static GetSaasDataUnitUsageResponseBodyTimeSeries build(java.util.Map<String, ?> map) throws Exception {
            GetSaasDataUnitUsageResponseBodyTimeSeries self = new GetSaasDataUnitUsageResponseBodyTimeSeries();
            return TeaModel.build(map, self);
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeries setDataUnit(String dataUnit) {
            this.dataUnit = dataUnit;
            return this;
        }
        public String getDataUnit() {
            return this.dataUnit;
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeries setScenes(java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeriesScenes> scenes) {
            this.scenes = scenes;
            return this;
        }
        public java.util.List<GetSaasDataUnitUsageResponseBodyTimeSeriesScenes> getScenes() {
            return this.scenes;
        }

        public GetSaasDataUnitUsageResponseBodyTimeSeries setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class GetSaasDataUnitUsageResponseBodyWarnings extends TeaModel {
        /**
         * <p>The notice code. Valid values include DATA_INCOMPLETE and DATA_UNIT_PENDING.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_INCOMPLETE</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The content of the product notice.</p>
         * 
         * <strong>example:</strong>
         * <p>Some usage data is not ready yet</p>
         */
        @NameInMap("Message")
        public String message;

        public static GetSaasDataUnitUsageResponseBodyWarnings build(java.util.Map<String, ?> map) throws Exception {
            GetSaasDataUnitUsageResponseBodyWarnings self = new GetSaasDataUnitUsageResponseBodyWarnings();
            return TeaModel.build(map, self);
        }

        public GetSaasDataUnitUsageResponseBodyWarnings setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetSaasDataUnitUsageResponseBodyWarnings setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

}
