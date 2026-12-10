// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCurrentResult extends TeaModel {
    /**
     * <p>The number of deduplicated conflicts by target identity in the current successful result. A value of zero does not indicate the absence of quality prompts.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("conflictCount")
    public Long conflictCount;

    /**
     * <p>The number of deduplicated conflicts calculated separately for the four object types, without aggregating comparison pairs and conflict tags.</p>
     */
    @NameInMap("countsByType")
    public AlertTargetConflictCountsByType countsByType;

    /**
     * <p>The data basis. CURRENT_UNIFIED_DB_AT_DETECTION indicates the unified database read during detection execution, rather than a historical dry run or the current configuration for each query.</p>
     * 
     * <strong>example:</strong>
     * <p>CURRENT_UNIFIED_DB_AT_DETECTION</p>
     */
    @NameInMap("dataBasis")
    public String dataBasis;

    /**
     * <p>The time when this result was atomically published in ISO 8601 format, including the time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:02:10+08:00</p>
     */
    @NameInMap("publishedAt")
    public String publishedAt;

    /**
     * <p>The total number of configuration quality prompts independent of content conflicts. You can retrieve these prompts by paginating through the CONFIG_QUALITY list.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("qualityIssueCount")
    public Long qualityIssueCount;

    /**
     * <p>The end time of the read interval for the current round in ISO 8601 format, including the time zone. A single instantaneous snapshot for the entire account is not guaranteed.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:02:07+08:00</p>
     */
    @NameInMap("readCompletedAt")
    public String readCompletedAt;

    /**
     * <p>The start time of the read interval for the current round in ISO 8601 format, including the time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("readStartedAt")
    public String readStartedAt;

    /**
     * <p>The opaque version of the latest successfully published result. It can only match the current result and cannot be used for historical browsing.</p>
     * 
     * <strong>example:</strong>
     * <p>example-d2</p>
     */
    @NameInMap("resultVersion")
    public String resultVersion;

    /**
     * <p>The fixed comparison rule version that generated this successful result.</p>
     * 
     * <strong>example:</strong>
     * <p>compare-rule-2026-11-01</p>
     */
    @NameInMap("ruleVersion")
    public String ruleVersion;

    /**
     * <p>The detection scope. The fixed scope for the current phase is CMS/ARMS compared against OBS. sourceSystems and objectTypes are string arrays, and the two scope markers are Boolean values, excluding scheduling.</p>
     */
    @NameInMap("scope")
    public AlertTargetConflictScope scope;

    public static AlertTargetConflictCurrentResult build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictCurrentResult self = new AlertTargetConflictCurrentResult();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictCurrentResult setConflictCount(Long conflictCount) {
        this.conflictCount = conflictCount;
        return this;
    }
    public Long getConflictCount() {
        return this.conflictCount;
    }

    public AlertTargetConflictCurrentResult setCountsByType(AlertTargetConflictCountsByType countsByType) {
        this.countsByType = countsByType;
        return this;
    }
    public AlertTargetConflictCountsByType getCountsByType() {
        return this.countsByType;
    }

    public AlertTargetConflictCurrentResult setDataBasis(String dataBasis) {
        this.dataBasis = dataBasis;
        return this;
    }
    public String getDataBasis() {
        return this.dataBasis;
    }

    public AlertTargetConflictCurrentResult setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }
    public String getPublishedAt() {
        return this.publishedAt;
    }

    public AlertTargetConflictCurrentResult setQualityIssueCount(Long qualityIssueCount) {
        this.qualityIssueCount = qualityIssueCount;
        return this;
    }
    public Long getQualityIssueCount() {
        return this.qualityIssueCount;
    }

    public AlertTargetConflictCurrentResult setReadCompletedAt(String readCompletedAt) {
        this.readCompletedAt = readCompletedAt;
        return this;
    }
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    public AlertTargetConflictCurrentResult setReadStartedAt(String readStartedAt) {
        this.readStartedAt = readStartedAt;
        return this;
    }
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    public AlertTargetConflictCurrentResult setResultVersion(String resultVersion) {
        this.resultVersion = resultVersion;
        return this;
    }
    public String getResultVersion() {
        return this.resultVersion;
    }

    public AlertTargetConflictCurrentResult setRuleVersion(String ruleVersion) {
        this.ruleVersion = ruleVersion;
        return this;
    }
    public String getRuleVersion() {
        return this.ruleVersion;
    }

    public AlertTargetConflictCurrentResult setScope(AlertTargetConflictScope scope) {
        this.scope = scope;
        return this;
    }
    public AlertTargetConflictScope getScope() {
        return this.scope;
    }

}
