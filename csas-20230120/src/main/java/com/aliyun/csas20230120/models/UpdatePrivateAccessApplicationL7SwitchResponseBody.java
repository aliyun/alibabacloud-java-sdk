// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class UpdatePrivateAccessApplicationL7SwitchResponseBody extends TeaModel {
    /**
     * <p>The Layer 7 access switch configuration of the internal access application after this update.</p>
     */
    @NameInMap("L7Switch")
    public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch l7Switch;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BE4FB974-11BC-5453-9BE1-1606A73EACA6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdatePrivateAccessApplicationL7SwitchResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdatePrivateAccessApplicationL7SwitchResponseBody self = new UpdatePrivateAccessApplicationL7SwitchResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdatePrivateAccessApplicationL7SwitchResponseBody setL7Switch(UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch l7Switch) {
        this.l7Switch = l7Switch;
        return this;
    }
    public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch getL7Switch() {
        return this.l7Switch;
    }

    public UpdatePrivateAccessApplicationL7SwitchResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges extends TeaModel {
        /**
         * <p>The start port. The value must be less than or equal to the end port.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("Begin")
        public Integer begin;

        /**
         * <p>The end port. The value must be greater than or equal to the start port.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("End")
        public Integer end;

        public static UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges self = new UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges setBegin(Integer begin) {
            this.begin = begin;
            return this;
        }
        public Integer getBegin() {
            return this.begin;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges setEnd(Integer end) {
            this.end = end;
            return this;
        }
        public Integer getEnd() {
            return this.end;
        }

    }

    public static class UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths extends TeaModel {
        /**
         * <p>The list of HTTP request methods allowed for the paths in this group. An empty value indicates that request methods are not restricted.</p>
         */
        @NameInMap("AllowMethods")
        public java.util.List<String> allowMethods;

        /**
         * <p>The list of URL paths allowed for access in this group. You must specify at least 1 path and up to 20 paths. The paths match the path part of the request, excluding the protocol, domain name, and query parameters.</p>
         */
        @NameInMap("Urls")
        public java.util.List<String> urls;

        public static UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths self = new UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths setAllowMethods(java.util.List<String> allowMethods) {
            this.allowMethods = allowMethods;
            return this;
        }
        public java.util.List<String> getAllowMethods() {
            return this.allowMethods;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths setUrls(java.util.List<String> urls) {
            this.urls = urls;
            return this;
        }
        public java.util.List<String> getUrls() {
            return this.urls;
        }

    }

    public static class UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch extends TeaModel {
        /**
         * <p>The ID of the internal access application.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-application-e12860ef6c48****</p>
         */
        @NameInMap("ApplicationId")
        public String applicationId;

        /**
         * <p>The device tag marking switch. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("DevTagMarkStatus")
        public String devTagMarkStatus;

        /**
         * <p>The download audit switch for sensitive applications. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("DownloadAuditStatus")
        public String downloadAuditStatus;

        /**
         * <p>The effective port ranges for Layer 7 access, which are the intersection of the ports specified in this request and the configured port ranges of the internal access application. If Status is set to <strong>Disabled</strong>, an empty set is returned.</p>
         */
        @NameInMap("PortRanges")
        public java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges> portRanges;

        /**
         * <p>The source IP marking switch. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Disabled</p>
         */
        @NameInMap("SrcIpMarkStatus")
        public String srcIpMarkStatus;

        /**
         * <p>The master switch for the Layer 7 access switch of the internal access application. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The request timeout period in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("TimeoutSec")
        public Integer timeoutSec;

        /**
         * <p>The URL list type of the application. Allow indicates a whitelist, which allows only requests that match any rule group. Block indicates a blacklist, which blocks only requests that match any rule group. If no valid rules exist, access is not restricted.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow</p>
         */
        @NameInMap("UrlAccessMode")
        public String urlAccessMode;

        /**
         * <p>The maximum number of paths that the current tenant can configure in each URL rule group. Default value: 20. Exact paths and wildcard paths are counted together. A value of 0 indicates that only request methods can be configured.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("UrlAccessPathLimit")
        public Long urlAccessPathLimit;

        /**
         * <p>The URL access whitelist rules for the application. This parameter takes effect only when Status is set to Enabled. An empty value indicates that URLs and request methods are not restricted. A request passes the URL check only when both the request path and the method match any rule group. Otherwise, the request is blocked. Passing the URL check does not allow requests that are already blocked by the access policy.</p>
         */
        @NameInMap("UrlAccessPaths")
        public java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths> urlAccessPaths;

        /**
         * <p>The user marking switch. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("UserMarkStatus")
        public String userMarkStatus;

        /**
         * <p>The host anti-bypass switch. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: Enabled.</li>
         * <li><strong>Disabled</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        @NameInMap("ZeroTrustStatus")
        public String zeroTrustStatus;

        public static UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch self = new UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setApplicationId(String applicationId) {
            this.applicationId = applicationId;
            return this;
        }
        public String getApplicationId() {
            return this.applicationId;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setDevTagMarkStatus(String devTagMarkStatus) {
            this.devTagMarkStatus = devTagMarkStatus;
            return this;
        }
        public String getDevTagMarkStatus() {
            return this.devTagMarkStatus;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setDownloadAuditStatus(String downloadAuditStatus) {
            this.downloadAuditStatus = downloadAuditStatus;
            return this;
        }
        public String getDownloadAuditStatus() {
            return this.downloadAuditStatus;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setPortRanges(java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges> portRanges) {
            this.portRanges = portRanges;
            return this;
        }
        public java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchPortRanges> getPortRanges() {
            return this.portRanges;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setSrcIpMarkStatus(String srcIpMarkStatus) {
            this.srcIpMarkStatus = srcIpMarkStatus;
            return this;
        }
        public String getSrcIpMarkStatus() {
            return this.srcIpMarkStatus;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setTimeoutSec(Integer timeoutSec) {
            this.timeoutSec = timeoutSec;
            return this;
        }
        public Integer getTimeoutSec() {
            return this.timeoutSec;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setUrlAccessMode(String urlAccessMode) {
            this.urlAccessMode = urlAccessMode;
            return this;
        }
        public String getUrlAccessMode() {
            return this.urlAccessMode;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setUrlAccessPathLimit(Long urlAccessPathLimit) {
            this.urlAccessPathLimit = urlAccessPathLimit;
            return this;
        }
        public Long getUrlAccessPathLimit() {
            return this.urlAccessPathLimit;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setUrlAccessPaths(java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths> urlAccessPaths) {
            this.urlAccessPaths = urlAccessPaths;
            return this;
        }
        public java.util.List<UpdatePrivateAccessApplicationL7SwitchResponseBodyL7SwitchUrlAccessPaths> getUrlAccessPaths() {
            return this.urlAccessPaths;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setUserMarkStatus(String userMarkStatus) {
            this.userMarkStatus = userMarkStatus;
            return this;
        }
        public String getUserMarkStatus() {
            return this.userMarkStatus;
        }

        public UpdatePrivateAccessApplicationL7SwitchResponseBodyL7Switch setZeroTrustStatus(String zeroTrustStatus) {
            this.zeroTrustStatus = zeroTrustStatus;
            return this;
        }
        public String getZeroTrustStatus() {
            return this.zeroTrustStatus;
        }

    }

}
