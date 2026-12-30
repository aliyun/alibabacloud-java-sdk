// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class UpdatePrivateAccessApplicationL7SwitchRequest extends TeaModel {
    /**
     * <p>The ID of the internal access application. Required.</p>
     * 
     * <strong>example:</strong>
     * <p>pa-application-e12860ef6c48****</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The device tag marking switch. Required. Valid values:</p>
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
     * <p>The download audit switch for sensitive applications. Optional. Valid values:</p>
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
     * <p>The port ranges for the internal access application. Multiple port ranges must not be duplicated or overlap. You can specify up to 50 port ranges. This parameter takes effect and is verified only when Status is set to <strong>Enabled</strong>. If this parameter is not specified or an empty set is specified when Status is set to <strong>Enabled</strong>, the default ports 80, 443, 8080, and 465 are used. The effective ports are the intersection of the ports specified in this request and the configured port ranges of the internal access application.</p>
     */
    @NameInMap("PortRanges")
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestPortRanges> portRanges;

    /**
     * <p>The source IP marking switch. Required. Valid values:</p>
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
     * <p>The master switch for the Layer 7 access switch of the internal access application. Required. Valid values:</p>
     * <ul>
     * <li><strong>Enabled</strong>: Enabled.</li>
     * <li><strong>Disabled</strong>: Disabled.</li>
     * </ul>
     * <p>When this parameter is set to <strong>Disabled</strong>, PortRanges is neither verified nor saved.</p>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The request timeout period in seconds. Valid values: 1 to 3600. Default value: 60. If this parameter is not specified or an invalid value is specified, the default value 60 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("TimeoutSec")
    public Integer timeoutSec;

    /**
     * <p>The URL list type of the application, which takes effect for all rule groups. Allow indicates a whitelist, which allows only requests that match any rule group. Block indicates a blacklist, which blocks only requests that match any rule group. If no valid rules exist, access is not restricted. If this parameter is not specified, the original list type is retained. For the first configuration, the default value is Allow.</p>
     * 
     * <strong>example:</strong>
     * <p>Allow</p>
     */
    @NameInMap("UrlAccessMode")
    public String urlAccessMode;

    /**
     * <p>The URL access whitelist rules for the application. You can specify up to 20 rule groups. The size of the JSON-serialized string cannot exceed 2,048 bytes. This parameter takes effect only when Status is set to Enabled. A request passes the URL check only when both the path and the method match any rule group. Otherwise, the request is blocked. Requests that are already blocked by access policies are not allowed even if they pass the URL check. If this parameter is not specified or an empty array is specified, the original rules are cleared. The rules are also cleared when Status is set to Disabled.</p>
     */
    @NameInMap("UrlAccessPaths")
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths> urlAccessPaths;

    /**
     * <p>The list of URL access rule groups for the application, committed as a JSON array. You can specify up to 20 groups. This parameter takes effect only when application access hardening is enabled. A request matches a rule group only when both the request path and the request method meet the conditions of the same group. Do not specify this parameter and UrlAccessPaths at the same time. If you specify an empty array, omit both path parameters, or disable application access hardening, the original rules are cleared.</p>
     */
    @NameInMap("UrlAccessPathsV2")
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2> urlAccessPathsV2;

    /**
     * <p>The user marking switch. Required. Valid values:</p>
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
     * <p>The host anti-bypass switch. Required. Valid values:</p>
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

    public static UpdatePrivateAccessApplicationL7SwitchRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePrivateAccessApplicationL7SwitchRequest self = new UpdatePrivateAccessApplicationL7SwitchRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setDevTagMarkStatus(String devTagMarkStatus) {
        this.devTagMarkStatus = devTagMarkStatus;
        return this;
    }
    public String getDevTagMarkStatus() {
        return this.devTagMarkStatus;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setDownloadAuditStatus(String downloadAuditStatus) {
        this.downloadAuditStatus = downloadAuditStatus;
        return this;
    }
    public String getDownloadAuditStatus() {
        return this.downloadAuditStatus;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setPortRanges(java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestPortRanges> portRanges) {
        this.portRanges = portRanges;
        return this;
    }
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestPortRanges> getPortRanges() {
        return this.portRanges;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setSrcIpMarkStatus(String srcIpMarkStatus) {
        this.srcIpMarkStatus = srcIpMarkStatus;
        return this;
    }
    public String getSrcIpMarkStatus() {
        return this.srcIpMarkStatus;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setTimeoutSec(Integer timeoutSec) {
        this.timeoutSec = timeoutSec;
        return this;
    }
    public Integer getTimeoutSec() {
        return this.timeoutSec;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setUrlAccessMode(String urlAccessMode) {
        this.urlAccessMode = urlAccessMode;
        return this;
    }
    public String getUrlAccessMode() {
        return this.urlAccessMode;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setUrlAccessPaths(java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths> urlAccessPaths) {
        this.urlAccessPaths = urlAccessPaths;
        return this;
    }
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths> getUrlAccessPaths() {
        return this.urlAccessPaths;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setUrlAccessPathsV2(java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2> urlAccessPathsV2) {
        this.urlAccessPathsV2 = urlAccessPathsV2;
        return this;
    }
    public java.util.List<UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2> getUrlAccessPathsV2() {
        return this.urlAccessPathsV2;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setUserMarkStatus(String userMarkStatus) {
        this.userMarkStatus = userMarkStatus;
        return this;
    }
    public String getUserMarkStatus() {
        return this.userMarkStatus;
    }

    public UpdatePrivateAccessApplicationL7SwitchRequest setZeroTrustStatus(String zeroTrustStatus) {
        this.zeroTrustStatus = zeroTrustStatus;
        return this;
    }
    public String getZeroTrustStatus() {
        return this.zeroTrustStatus;
    }

    public static class UpdatePrivateAccessApplicationL7SwitchRequestPortRanges extends TeaModel {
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

        public static UpdatePrivateAccessApplicationL7SwitchRequestPortRanges build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchRequestPortRanges self = new UpdatePrivateAccessApplicationL7SwitchRequestPortRanges();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestPortRanges setBegin(Integer begin) {
            this.begin = begin;
            return this;
        }
        public Integer getBegin() {
            return this.begin;
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestPortRanges setEnd(Integer end) {
            this.end = end;
            return this;
        }
        public Integer getEnd() {
            return this.end;
        }

    }

    public static class UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths extends TeaModel {
        /**
         * <p>The list of HTTP request methods allowed for the paths in this group. You can specify up to 7 methods. If this parameter is not specified or an empty array is specified, the request methods are not restricted.</p>
         */
        @NameInMap("AllowMethods")
        public java.util.List<String> allowMethods;

        /**
         * <p>The list of URL paths allowed for access in this group. You must specify at least 1 path and up to 20 paths. The paths match the path part of the request, excluding the protocol, domain name, and query parameters.</p>
         */
        @NameInMap("Urls")
        public java.util.List<String> urls;

        public static UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths self = new UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths setAllowMethods(java.util.List<String> allowMethods) {
            this.allowMethods = allowMethods;
            return this;
        }
        public java.util.List<String> getAllowMethods() {
            return this.allowMethods;
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPaths setUrls(java.util.List<String> urls) {
            this.urls = urls;
            return this;
        }
        public java.util.List<String> getUrls() {
            return this.urls;
        }

    }

    public static class UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2 extends TeaModel {
        /**
         * <p>The list of HTTP request methods to match in this group. A whitelist allows only matched requests, and a blacklist blocks matched requests. If only paths are specified, all request methods are matched. If both paths and request methods are empty, this group is ignored.</p>
         */
        @NameInMap("AllowMethods")
        public java.util.List<String> allowMethods;

        /**
         * <p>The list of URL paths in this group. The number of paths in each group cannot exceed the value of UrlAccessPathLimit, and you can specify up to 20 wildcard paths. If only request methods are specified, all paths are matched.</p>
         */
        @NameInMap("Urls")
        public java.util.List<String> urls;

        public static UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2 build(java.util.Map<String, ?> map) throws Exception {
            UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2 self = new UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2();
            return TeaModel.build(map, self);
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2 setAllowMethods(java.util.List<String> allowMethods) {
            this.allowMethods = allowMethods;
            return this;
        }
        public java.util.List<String> getAllowMethods() {
            return this.allowMethods;
        }

        public UpdatePrivateAccessApplicationL7SwitchRequestUrlAccessPathsV2 setUrls(java.util.List<String> urls) {
            this.urls = urls;
            return this;
        }
        public java.util.List<String> getUrls() {
            return this.urls;
        }

    }

}
