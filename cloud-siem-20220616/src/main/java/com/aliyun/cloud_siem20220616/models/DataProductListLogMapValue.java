// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class DataProductListLogMapValue extends TeaModel {
    /**
     * <p>The log code.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_siem_config_log</p>
     */
    @NameInMap("LogCode")
    public String logCode;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>audit log</p>
     */
    @NameInMap("LogName")
    public String logName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>audit log</p>
     */
    @NameInMap("LogNameEn")
    public String logNameEn;

    /**
     * <p>The log language code used to display multilingual names.</p>
     * 
     * <strong>example:</strong>
     * <p>${sas.cloudsiem.prod.cloud_siem_aegis_crack_from_beaver}</p>
     */
    @NameInMap("LogNameKey")
    public String logNameKey;

    /**
     * <p>The log delivery status. Valid values:</p>
     * <ul>
     * <li>true: Delivering.  </li>
     * <li>false: Delivery disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Status")
    public Boolean status;

    /**
     * <p>Specifies whether the log delivery switch can be operated. Only the delegated administrator of Threat Analysis can operate the log delivery switch. Valid values:</p>
     * <ul>
     * <li>true: The switch can be operated.  </li>
     * <li>false: The switch cannot be operated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CanOperateOrNot")
    public Boolean canOperateOrNot;

    /**
     * <p>The topic of the log in the Logstore. It is an index field of the Logstore and can be used to distinguish different logs.</p>
     * 
     * <strong>example:</strong>
     * <p>sas_login_event</p>
     */
    @NameInMap("Topic")
    public String topic;

    /**
     * <p>The extended parameters.</p>
     */
    @NameInMap("ExtraParameters")
    public java.util.List<DataProductListLogMapValueExtraParameters> extraParameters;

    public static DataProductListLogMapValue build(java.util.Map<String, ?> map) throws Exception {
        DataProductListLogMapValue self = new DataProductListLogMapValue();
        return TeaModel.build(map, self);
    }

    public DataProductListLogMapValue setLogCode(String logCode) {
        this.logCode = logCode;
        return this;
    }
    public String getLogCode() {
        return this.logCode;
    }

    public DataProductListLogMapValue setLogName(String logName) {
        this.logName = logName;
        return this;
    }
    public String getLogName() {
        return this.logName;
    }

    public DataProductListLogMapValue setLogNameEn(String logNameEn) {
        this.logNameEn = logNameEn;
        return this;
    }
    public String getLogNameEn() {
        return this.logNameEn;
    }

    public DataProductListLogMapValue setLogNameKey(String logNameKey) {
        this.logNameKey = logNameKey;
        return this;
    }
    public String getLogNameKey() {
        return this.logNameKey;
    }

    public DataProductListLogMapValue setStatus(Boolean status) {
        this.status = status;
        return this;
    }
    public Boolean getStatus() {
        return this.status;
    }

    public DataProductListLogMapValue setCanOperateOrNot(Boolean canOperateOrNot) {
        this.canOperateOrNot = canOperateOrNot;
        return this;
    }
    public Boolean getCanOperateOrNot() {
        return this.canOperateOrNot;
    }

    public DataProductListLogMapValue setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

    public DataProductListLogMapValue setExtraParameters(java.util.List<DataProductListLogMapValueExtraParameters> extraParameters) {
        this.extraParameters = extraParameters;
        return this;
    }
    public java.util.List<DataProductListLogMapValueExtraParameters> getExtraParameters() {
        return this.extraParameters;
    }

    public static class DataProductListLogMapValueExtraParameters extends TeaModel {
        /**
         * <p>The identifier of the extended parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>flag</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the extended parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>value</p>
         */
        @NameInMap("Value")
        public String value;

        public static DataProductListLogMapValueExtraParameters build(java.util.Map<String, ?> map) throws Exception {
            DataProductListLogMapValueExtraParameters self = new DataProductListLogMapValueExtraParameters();
            return TeaModel.build(map, self);
        }

        public DataProductListLogMapValueExtraParameters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DataProductListLogMapValueExtraParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
