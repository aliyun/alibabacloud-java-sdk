// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateGatewayOptionShrinkRequest extends TeaModel {
    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li><p>zh: Chinese.</p>
     * </li>
     * <li><p>en: English.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>The gateway ID.</p>
     * 
     * <strong>example:</strong>
     * <p>421</p>
     */
    @NameInMap("GatewayId")
    public Long gatewayId;

    /**
     * <p>The details of the gateway options.</p>
     * <ul>
     * <li><p><strong>TraceDetails</strong>: the XTrace sampling description. Content: TraceEnabled specifies whether XTrace is enabled, and Sample specifies the sampling rate of XTrace.</p>
     * </li>
     * <li><p><strong>LogConfigDetails</strong>: the log delivery service description. Content: LogEnabled specifies whether log delivery to Simple Log Service (SLS) is enabled, ProjectName specifies the destination project for log delivery, and LogStoreName specifies the name of the Logstore.</p>
     * </li>
     * <li><p><strong>EnableHardwareAcceleration</strong>: specifies whether to enable hardware acceleration.</p>
     * </li>
     * <li><p><strong>DisableHttp2Alpn</strong>: specifies whether to disable the HTTP/2 protocol.</p>
     * </li>
     * <li><p><strong>EnableWaf</strong>: specifies whether to enable Web Application Firewall (WAF).</p>
     * </li>
     * </ul>
     * <p>Note: When this parameter is provided, it must include both the TraceDetails and LogConfigDetails sub-objects. Sub-fields such as TraceDetails.TraceEnable are required. If they are missing, InvalidParameter is returned.</p>
     */
    @NameInMap("GatewayOption")
    public String gatewayOptionShrink;

    /**
     * <p>The unique ID of the gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-83b0ddb569434f82b9fe8e4c60c4****</p>
     */
    @NameInMap("GatewayUniqueId")
    public String gatewayUniqueId;

    public static UpdateGatewayOptionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayOptionShrinkRequest self = new UpdateGatewayOptionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayOptionShrinkRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public UpdateGatewayOptionShrinkRequest setGatewayId(Long gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public Long getGatewayId() {
        return this.gatewayId;
    }

    public UpdateGatewayOptionShrinkRequest setGatewayOptionShrink(String gatewayOptionShrink) {
        this.gatewayOptionShrink = gatewayOptionShrink;
        return this;
    }
    public String getGatewayOptionShrink() {
        return this.gatewayOptionShrink;
    }

    public UpdateGatewayOptionShrinkRequest setGatewayUniqueId(String gatewayUniqueId) {
        this.gatewayUniqueId = gatewayUniqueId;
        return this;
    }
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

}
