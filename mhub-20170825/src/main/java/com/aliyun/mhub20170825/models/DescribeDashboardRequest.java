// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class DescribeDashboardRequest extends TeaModel {
    /**
     * <p>The AppKey of the application, which uniquely identifies the application.</p>
     * 
     * <strong>example:</strong>
     * <p>29201799</p>
     */
    @NameInMap("AppKey")
    public String appKey;

    /**
     * <p>The application type. Valid values:</p>
     * <ul>
     * <li>1: iOS.</li>
     * <li>2: Android.</li>
     * <li>8: Mobi web client.</li>
     * <li>9: Mobi mobile client.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AppType")
    public Integer appType;

    /**
     * <p>The application version. Default value: the latest version.</p>
     * 
     * <strong>example:</strong>
     * <p>4.8</p>
     */
    @NameInMap("AppVersion")
    public String appVersion;

    /**
     * <p>The end time of the query. The value is a UNIX timestamp accurate to milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1681985390256</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>An unused field.</p>
     * 
     * <strong>example:</strong>
     * <p>deprecated</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The sub-query action. This parameter takes effect only when ServiceName is set to apm. Valid sub-queries: query application versions, query performance monitoring overview, and query crash overview.</p>
     * 
     * <strong>example:</strong>
     * <p>queryAppVersions</p>
     */
    @NameInMap("ProxyAction")
    public String proxyAction;

    /**
     * <p>The product name.</p>
     * 
     * <strong>example:</strong>
     * <p>mqc</p>
     */
    @NameInMap("ServiceName")
    public String serviceName;

    /**
     * <p>The start time of the query. The value is a UNIX timestamp accurate to milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1681369984564</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDashboardRequest self = new DescribeDashboardRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDashboardRequest setAppKey(String appKey) {
        this.appKey = appKey;
        return this;
    }
    public String getAppKey() {
        return this.appKey;
    }

    public DescribeDashboardRequest setAppType(Integer appType) {
        this.appType = appType;
        return this;
    }
    public Integer getAppType() {
        return this.appType;
    }

    public DescribeDashboardRequest setAppVersion(String appVersion) {
        this.appVersion = appVersion;
        return this;
    }
    public String getAppVersion() {
        return this.appVersion;
    }

    public DescribeDashboardRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeDashboardRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public DescribeDashboardRequest setProxyAction(String proxyAction) {
        this.proxyAction = proxyAction;
        return this;
    }
    public String getProxyAction() {
        return this.proxyAction;
    }

    public DescribeDashboardRequest setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }
    public String getServiceName() {
        return this.serviceName;
    }

    public DescribeDashboardRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
