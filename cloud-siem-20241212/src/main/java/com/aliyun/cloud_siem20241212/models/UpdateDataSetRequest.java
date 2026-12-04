// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateDataSetRequest extends TeaModel {
    /**
     * <p>The dataset description.</p>
     * 
     * <strong>example:</strong>
     * <p>lmftest desc</p>
     */
    @NameInMap("DataSetDescription")
    public String dataSetDescription;

    /**
     * <p>The name of the uploaded dataset file.</p>
     * 
     * <strong>example:</strong>
     * <p>cloudsiem-dataset/1358117679873357_1743387731614.csv</p>
     */
    @NameInMap("DataSetFileName")
    public String dataSetFileName;

    /**
     * <p>The dataset ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dataset-10iy8mbifnb4gniv****</p>
     */
    @NameInMap("DataSetId")
    public String dataSetId;

    /**
     * <p>The dataset name.</p>
     * 
     * <strong>example:</strong>
     * <p>lmftest</p>
     */
    @NameInMap("DataSetName")
    public String dataSetName;

    /**
     * <p>The dataset status. Valid values:</p>
     * <ul>
     * <li>0: deleted</li>
     * <li>1: enabled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DataSetStatus")
    public Integer dataSetStatus;

    /**
     * <p>The types of IP addresses recognized by the recognizer.</p>
     */
    @NameInMap("IpWhitelistRecognizers")
    public java.util.List<UpdateDataSetRequestIpWhitelistRecognizers> ipWhitelistRecognizers;

    /**
     * <p>The language of the response message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong> (default): Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The region of the data management center for threat analysis. Select the region of the management center based on the region where your assets are located. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets are located in the Chinese mainland.</li>
     * <li>ap-southeast-1: Assets are located outside the Chinese mainland.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the member whose perspective the administrator assumes.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    public static UpdateDataSetRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataSetRequest self = new UpdateDataSetRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDataSetRequest setDataSetDescription(String dataSetDescription) {
        this.dataSetDescription = dataSetDescription;
        return this;
    }
    public String getDataSetDescription() {
        return this.dataSetDescription;
    }

    public UpdateDataSetRequest setDataSetFileName(String dataSetFileName) {
        this.dataSetFileName = dataSetFileName;
        return this;
    }
    public String getDataSetFileName() {
        return this.dataSetFileName;
    }

    public UpdateDataSetRequest setDataSetId(String dataSetId) {
        this.dataSetId = dataSetId;
        return this;
    }
    public String getDataSetId() {
        return this.dataSetId;
    }

    public UpdateDataSetRequest setDataSetName(String dataSetName) {
        this.dataSetName = dataSetName;
        return this;
    }
    public String getDataSetName() {
        return this.dataSetName;
    }

    public UpdateDataSetRequest setDataSetStatus(Integer dataSetStatus) {
        this.dataSetStatus = dataSetStatus;
        return this;
    }
    public Integer getDataSetStatus() {
        return this.dataSetStatus;
    }

    public UpdateDataSetRequest setIpWhitelistRecognizers(java.util.List<UpdateDataSetRequestIpWhitelistRecognizers> ipWhitelistRecognizers) {
        this.ipWhitelistRecognizers = ipWhitelistRecognizers;
        return this;
    }
    public java.util.List<UpdateDataSetRequestIpWhitelistRecognizers> getIpWhitelistRecognizers() {
        return this.ipWhitelistRecognizers;
    }

    public UpdateDataSetRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateDataSetRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateDataSetRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public static class UpdateDataSetRequestIpWhitelistRecognizers extends TeaModel {
        /**
         * <p>The automatic recognition status. Valid values:</p>
         * <ul>
         * <li>enabled: enabled</li>
         * <li>disabled: disabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        @NameInMap("AutoRecognizeStatus")
        public String autoRecognizeStatus;

        /**
         * <p>The type of IP address recognized by the recognizer. Valid values:</p>
         * <ul>
         * <li>sas_vulnerability_scanner_ip: the IP address of the Security Center web vulnerability scanner</li>
         * <li>waf_back_source_ip: the back-to-origin IP addresses of Web Application Firewall (WAF)</li>
         * <li>ddos_back_source_ip: the back-to-origin IP addresses of Anti-DDoS</li>
         * <li>esa_back_source_ip: the back-to-origin node IP addresses of Edge Security Acceleration (ESA)</li>
         * <li>ecs_public_ip: the public IP addresses of Elastic Computing Service (ECS) servers</li>
         * <li>slb_public_ip: the public IP addresses of load balancing SLB instances</li>
         * <li>vpc_eip: the elastic IP address (EIP)</li>
         * <li>cdn_back_source_ip: the back-to-origin IP addresses of Content Delivery Network (CDN)</li>
         * <li>ga_back_source_ip: the back-to-origin IP addresses of Global Accelerator (GA)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cdn_back_source_ip</p>
         */
        @NameInMap("IpWhitelistRecognizerType")
        public String ipWhitelistRecognizerType;

        /**
         * <p>The recognition scope. Valid values:</p>
         * <ul>
         * <li>current_account: the current account only</li>
         * <li>rd_accounts: accounts in the resource directory</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>current_account</p>
         */
        @NameInMap("RecognizeScope")
        public String recognizeScope;

        public static UpdateDataSetRequestIpWhitelistRecognizers build(java.util.Map<String, ?> map) throws Exception {
            UpdateDataSetRequestIpWhitelistRecognizers self = new UpdateDataSetRequestIpWhitelistRecognizers();
            return TeaModel.build(map, self);
        }

        public UpdateDataSetRequestIpWhitelistRecognizers setAutoRecognizeStatus(String autoRecognizeStatus) {
            this.autoRecognizeStatus = autoRecognizeStatus;
            return this;
        }
        public String getAutoRecognizeStatus() {
            return this.autoRecognizeStatus;
        }

        public UpdateDataSetRequestIpWhitelistRecognizers setIpWhitelistRecognizerType(String ipWhitelistRecognizerType) {
            this.ipWhitelistRecognizerType = ipWhitelistRecognizerType;
            return this;
        }
        public String getIpWhitelistRecognizerType() {
            return this.ipWhitelistRecognizerType;
        }

        public UpdateDataSetRequestIpWhitelistRecognizers setRecognizeScope(String recognizeScope) {
            this.recognizeScope = recognizeScope;
            return this;
        }
        public String getRecognizeScope() {
            return this.recognizeScope;
        }

    }

}
