// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class AddDnsGtmMonitorRequest extends TeaModel {
    /**
     * <p>The ID of the address pool. &lt;props=&quot;china&quot;&gt;You can obtain the ID by calling the <a href="https://www.alibabacloud.com/help/en/dns/api-alidns-2015-01-09-describednsgtminstanceaddresspools">DescribeDnsGtmInstanceAddressPools</a> operation.
     * &lt;props=&quot;intl&quot;&gt;You can obtain the ID by calling the <a href="https://www.alibabacloud.com/help/zh/dns/api-alidns-2015-01-09-describednsgtminstanceaddresspools?spm=a2c63.p38356.help-menu-search-29697.d_0">DescribeDnsGtmInstanceAddressPools</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>po**</p>
     */
    @NameInMap("AddrPoolId")
    public String addrPoolId;

    /**
     * <p>The number of consecutive health checks.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EvaluationCount")
    public Integer evaluationCount;

    /**
     * <p>The health check interval. Unit: seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("Interval")
    public Integer interval;

    /**
     * <p>The list of monitoring city nodes.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("IspCityNode")
    public java.util.List<AddDnsGtmMonitorRequestIspCityNode> ispCityNode;

    /**
     * <p>The language of specific response parameters. Default value: en. Valid values: en, zh, and ja.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The extension information, including the parameters required for health checks of different protocols:</p>
     * <ul>
     * <li><p>HTTP(S):</p>
     * <ul>
     * <li>port: the Health Check Port.</li>
     * <li>host: the host Settings.</li>
     * <li>path: the URL path.</li>
     * <li>code: If the return code is greater than a certain value, the health check is considered failed.</li>
     * <li>failureRate: the failure rate.</li>
     * <li>sni: specifies whether to enable Server Name Indication (SNI). This parameter is valid only when the protocol is HTTPS. Valid values:<ul>
     * <li>true: enabled.</li>
     * <li>false: disabled.</li>
     * </ul>
     * </li>
     * <li>nodeType: the type of the health check monitoring node when the IPAM pool type is DOMAIN. Valid values:<ul>
     * <li>IPV4</li>
     * <li>IPV6</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li><p>PING:</p>
     * <ul>
     * <li>failureRate: the failure rate.</li>
     * <li>packetNum: the number of ping packets.</li>
     * <li>packetLossRate: the ping packet loss rate.</li>
     * <li>nodeType: the type of the health check monitoring node when the IPAM pool type is DOMAIN. Valid values:<ul>
     * <li>IPV4</li>
     * <li>IPV6</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * <li><p>TCP:</p>
     * <ul>
     * <li>port: the Health Check Port.</li>
     * <li>failureRate: the failure rate.</li>
     * <li>nodeType: the type of the health check monitoring node when the IPAM pool type is DOMAIN. Valid values:<ul>
     * <li>IPV4</li>
     * <li>IPV6</li>
     * </ul>
     * </li>
     * </ul>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This field must be specified as a JSON character string.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;failureRate&quot;:50,&quot;port&quot;:80}</p>
     */
    @NameInMap("MonitorExtendInfo")
    public String monitorExtendInfo;

    /**
     * <p>The protocol used for the health check. Valid values:</p>
     * <ul>
     * <li>HTTP</li>
     * <li>HTTPS</li>
     * <li>PING</li>
     * <li>TCP</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TCP</p>
     */
    @NameInMap("ProtocolType")
    public String protocolType;

    /**
     * <p>The timeout period. Unit: milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3000</p>
     */
    @NameInMap("Timeout")
    public Integer timeout;

    public static AddDnsGtmMonitorRequest build(java.util.Map<String, ?> map) throws Exception {
        AddDnsGtmMonitorRequest self = new AddDnsGtmMonitorRequest();
        return TeaModel.build(map, self);
    }

    public AddDnsGtmMonitorRequest setAddrPoolId(String addrPoolId) {
        this.addrPoolId = addrPoolId;
        return this;
    }
    public String getAddrPoolId() {
        return this.addrPoolId;
    }

    public AddDnsGtmMonitorRequest setEvaluationCount(Integer evaluationCount) {
        this.evaluationCount = evaluationCount;
        return this;
    }
    public Integer getEvaluationCount() {
        return this.evaluationCount;
    }

    public AddDnsGtmMonitorRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public AddDnsGtmMonitorRequest setIspCityNode(java.util.List<AddDnsGtmMonitorRequestIspCityNode> ispCityNode) {
        this.ispCityNode = ispCityNode;
        return this;
    }
    public java.util.List<AddDnsGtmMonitorRequestIspCityNode> getIspCityNode() {
        return this.ispCityNode;
    }

    public AddDnsGtmMonitorRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public AddDnsGtmMonitorRequest setMonitorExtendInfo(String monitorExtendInfo) {
        this.monitorExtendInfo = monitorExtendInfo;
        return this;
    }
    public String getMonitorExtendInfo() {
        return this.monitorExtendInfo;
    }

    public AddDnsGtmMonitorRequest setProtocolType(String protocolType) {
        this.protocolType = protocolType;
        return this;
    }
    public String getProtocolType() {
        return this.protocolType;
    }

    public AddDnsGtmMonitorRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }
    public Integer getTimeout() {
        return this.timeout;
    }

    public static class AddDnsGtmMonitorRequestIspCityNode extends TeaModel {
        /**
         * <p>The city code of the monitoring node.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("CityCode")
        public String cityCode;

        /**
         * <p>The ISP code of the monitoring node.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("IspCode")
        public String ispCode;

        public static AddDnsGtmMonitorRequestIspCityNode build(java.util.Map<String, ?> map) throws Exception {
            AddDnsGtmMonitorRequestIspCityNode self = new AddDnsGtmMonitorRequestIspCityNode();
            return TeaModel.build(map, self);
        }

        public AddDnsGtmMonitorRequestIspCityNode setCityCode(String cityCode) {
            this.cityCode = cityCode;
            return this;
        }
        public String getCityCode() {
            return this.cityCode;
        }

        public AddDnsGtmMonitorRequestIspCityNode setIspCode(String ispCode) {
            this.ispCode = ispCode;
            return this;
        }
        public String getIspCode() {
            return this.ispCode;
        }

    }

}
