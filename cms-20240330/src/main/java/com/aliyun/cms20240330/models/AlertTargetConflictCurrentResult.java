// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCurrentResult extends TeaModel {
    /**
     * <p>当前成功结果按目标身份去重的冲突数；零不等于没有质量提示。</p>
     */
    @NameInMap("conflictCount")
    public Long conflictCount;

    /**
     * <p>四类对象分别统计的去重冲突数，不叠加比较对和冲突标签。</p>
     */
    @NameInMap("countsByType")
    public AlertTargetConflictCountsByType countsByType;

    /**
     * <p>CURRENT_UNIFIED_DB_AT_DETECTION：检测执行时读取的统一库，不是历史 dry-run 或每次查询的当前配置。</p>
     */
    @NameInMap("dataBasis")
    public String dataBasis;

    /**
     * <p>ISO 8601 格式，包含时区；本结果原子发布的时间。</p>
     */
    @NameInMap("publishedAt")
    public String publishedAt;

    /**
     * <p>独立于内容冲突的配置质量提示总数，可通过 CONFIG_QUALITY 列表分页读取。</p>
     */
    @NameInMap("qualityIssueCount")
    public Long qualityIssueCount;

    /**
     * <p>ISO 8601 格式，包含时区；本轮读取区间的结束，不承诺整户单瞬间快照。</p>
     */
    @NameInMap("readCompletedAt")
    public String readCompletedAt;

    /**
     * <p>ISO 8601 格式，包含时区；本轮读取区间的开始。</p>
     */
    @NameInMap("readStartedAt")
    public String readStartedAt;

    /**
     * <p>最新成功发布的不透明版本，只能匹配当前结果，不能用于历史浏览。</p>
     */
    @NameInMap("resultVersion")
    public String resultVersion;

    /**
     * <p>生成本次成功结果的固定比较规则版本。</p>
     */
    @NameInMap("ruleVersion")
    public String ruleVersion;

    /**
     * <p>本期固定范围为 CMS/ARMS 对照 OBS；sourceSystems、objectTypes 是字符串数组，两个范围标记为布尔值，不包含排班。</p>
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
