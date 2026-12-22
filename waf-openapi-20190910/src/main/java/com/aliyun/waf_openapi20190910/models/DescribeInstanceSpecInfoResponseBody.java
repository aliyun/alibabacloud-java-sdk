// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeInstanceSpecInfoResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the WAF instance. The value is a UNIX timestamp in the format of milliseconds.</p>
     * <blockquote>
     * <p>For instances that use the pay-as-you-go billing method, the returned value indicates the expiration time of the trial edition.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1677168000000</p>
     */
    @NameInMap("ExpireTime")
    public Long expireTime;

    /**
     * <p>The instance ID of the WAF instance.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-st2225l****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The specification information of the WAF instance. The information is returned as an array of <strong>Code</strong> and <strong>Value</strong> pairs. <strong>Code</strong> indicates the specification code, and <strong>Value</strong> indicates the corresponding specification value.</p>
     */
    @NameInMap("InstanceSpecInfos")
    public java.util.List<DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos> instanceSpecInfos;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>E906513E-F6B5-495E-98DC-7BA8****1D76</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The version of the WAF instance. Valid values:</p>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li><p><strong>version_3</strong>: Premium Edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_4</strong>: Business edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_5</strong>: Ultimate Edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_exclusive_cluster</strong>: virtual exclusive cluster edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_hybrid_clou_standard</strong>: hybrid cloud WAF edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_pro_asia</strong>: Premium Edition outside China.</p>
     * </li>
     * <li><p><strong>version_business_asia</strong>: Business edition outside China.</p>
     * </li>
     * <li><p><strong>version_enterprise_asia</strong>: Ultimate Edition outside China.</p>
     * </li>
     * <li><p><strong>version_exclusive_cluster_asia</strong>: virtual exclusive cluster edition outside China.</p>
     * </li>
     * <li><p><strong>version_hybrid_cloud_standard_asia</strong>: hybrid cloud WAF edition outside China.</p>
     * </li>
     * <li><p><strong>version_elastic_bill</strong>: pay-as-you-go billing method edition.</p>
     * </li>
     * <li><p><strong>version_elastic_bill_new</strong>: pay-as-you-go billing method 2.0 edition.</p>
     * </li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><p><strong>version_pro_china</strong>: Premium Edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_business_china</strong>: Business edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_enterprise_china</strong>: Ultimate Edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_exclusive_china</strong>: virtual exclusive cluster edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_hybrid_cloud_standard_china</strong>: hybrid cloud WAF edition in the Chinese mainland.</p>
     * </li>
     * <li><p><strong>version_pro</strong>: Premium Edition outside China.</p>
     * </li>
     * <li><p><strong>version_business</strong>: Business edition outside China.</p>
     * </li>
     * <li><p><strong>version_enterprise</strong>: Ultimate Edition outside China.</p>
     * </li>
     * <li><p><strong>version_exclusive</strong>: virtual exclusive cluster edition outside China.</p>
     * </li>
     * <li><p><strong>version_hybrid_cloud_standard</strong>: hybrid cloud WAF edition outside China.</p>
     * </li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;If the returned version parameter value is not in the preceding list, confirm that you are using an Alibaba Cloud China Website (<a href="http://www.aliyun.com">www.aliyun.com</a>) account.</p>
     * <p>&lt;props=&quot;intl&quot;&gt;If the returned version parameter value is not in the preceding list, confirm that you are using an Alibaba Cloud International Website (<a href="http://www.alibabacloud.com">www.alibabacloud.com</a>) account.</p>
     * 
     * <strong>example:</strong>
     * <p>version_3</p>
     */
    @NameInMap("Version")
    public String version;

    public static DescribeInstanceSpecInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstanceSpecInfoResponseBody self = new DescribeInstanceSpecInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeInstanceSpecInfoResponseBody setExpireTime(Long expireTime) {
        this.expireTime = expireTime;
        return this;
    }
    public Long getExpireTime() {
        return this.expireTime;
    }

    public DescribeInstanceSpecInfoResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeInstanceSpecInfoResponseBody setInstanceSpecInfos(java.util.List<DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos> instanceSpecInfos) {
        this.instanceSpecInfos = instanceSpecInfos;
        return this;
    }
    public java.util.List<DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos> getInstanceSpecInfos() {
        return this.instanceSpecInfos;
    }

    public DescribeInstanceSpecInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeInstanceSpecInfoResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos extends TeaModel {
        /**
         * <p>The specification code of the WAF instance. Valid values:</p>
         * <ul>
         * <li><strong>100</strong>: indicates whether HTTPS service protection is supported.</li>
         * <li><strong>101</strong>: the daily service traffic threshold.</li>
         * <li><strong>102</strong>: the mitigation threshold for HTTP flood attacks.</li>
         * <li><strong>103</strong>: the total number of domain names that can be added for protection.</li>
         * <li><strong>104</strong>: indicates whether wildcard domain names are supported.</li>
         * <li><strong>105</strong>: the number of custom mitigation policies (ACL access control) rules that can be configured.</li>
         * <li><strong>106</strong>: the number of back-to-origin IP addresses for domain names.</li>
         * <li><strong>107</strong>: indicates whether servers outside Alibaba Cloud are supported.</li>
         * <li><strong>108</strong>: indicates whether the custom advanced web access control feature is supported.</li>
         * <li><strong>109</strong>: indicates whether non-standard ports are supported.</li>
         * <li><strong>110</strong>: indicates whether the scan protection feature is supported.</li>
         * <li><strong>111</strong>: indicates whether data risk control is supported.</li>
         * <li><strong>112</strong>: the number of data risk control records that can be configured.</li>
         * <li><strong>113</strong>: the number of primary domain names (top-level domain names) that can be added for protection.</li>
         * <li><strong>114</strong>: the normal service bandwidth threshold.</li>
         * <li><strong>115</strong>: the number of attached domain name packages.</li>
         * <li><strong>116</strong>: indicates whether adding ECS IP addresses under different Alibaba Cloud accounts as origin server IP addresses is supported.</li>
         * <li><strong>117</strong>: indicates whether adding Web Hosting IP addresses as origin server IP addresses is supported.</li>
         * <li><strong>118</strong>: the number of data risk control rule scenarios that can be configured.</li>
         * <li><strong>119</strong>: indicates whether the semantics analysis DPI engine feature is supported.</li>
         * <li><strong>12</strong>: indicates whether the service network traffic analysis feature is supported.</li>
         * <li><strong>120</strong>: indicates whether ICP filing verification is required for domain names added for protection.</li>
         * <li><strong>121</strong>: indicates whether custom mitigation policies (HTTP flood attack prevention) rules can be configured.</li>
         * <li><strong>122</strong>: the number of custom mitigation policies (HTTP flood attack prevention) rules that can be configured.</li>
         * <li><strong>123</strong>: indicates whether the region-level IP blacklist feature is supported.</li>
         * <li><strong>124</strong>: indicates whether web tamper-proofing is supported.</li>
         * <li><strong>125</strong>: the number of custom tamper-proofing protection rules that can be configured.</li>
         * <li><strong>126</strong>: indicates whether log collection is supported.</li>
         * <li><strong>127</strong>: the number of non-standard ports that can be added.</li>
         * <li><strong>128</strong>: the HTTP protocol ports that can be added.</li>
         * <li><strong>129</strong>: the HTTPS protocol ports that can be added.</li>
         * <li><strong>13</strong>: indicates whether switching the HTTP flood protection mode is supported.</li>
         * <li><strong>130</strong>: indicates whether attacker profiling is supported.</li>
         * <li><strong>131</strong>: indicates whether the sensitive information leak prevention feature is supported.</li>
         * <li><strong>132</strong>: the number of sensitive information leak prevention rules that can be configured.</li>
         * <li><strong>133</strong>: the condition fields that can be used in custom mitigation policies and whitelist policies.</li>
         * <li><strong>134</strong>: the number of attached exclusive IP addresses.</li>
         * <li><strong>135</strong>: indicates whether the data dashboard feature is supported.</li>
         * <li><strong>136</strong>: the number of supported data dashboards.</li>
         * <li><strong>137</strong>: indicates whether the deep learning engine feature is supported.</li>
         * <li><strong>138</strong>: indicates whether full logs are supported.</li>
         * <li><strong>139</strong>: the storage duration of full logs.</li>
         * <li><strong>14</strong>: indicates whether viewing HTTP flood attack log details is supported.</li>
         * <li><strong>140</strong>: the maximum storage capacity of full logs.</li>
         * <li><strong>141</strong>: indicates whether the alerting settings feature is supported.</li>
         * <li><strong>142</strong>: the number of times the full log storage space can be cleared.</li>
         * <li><strong>143</strong>: indicates whether custom protection rule groups are supported.</li>
         * <li><strong>144</strong>: the number of custom rule groups that can be configured.</li>
         * <li><strong>145</strong>: indicates whether the general gateway proxy for protection modules is supported.</li>
         * <li><strong>146</strong>: indicates whether the general rule proxy for protection modules is supported.</li>
         * <li><strong>147</strong>: indicates whether the security expert service platform is supported.</li>
         * <li><strong>148</strong>: indicates whether trial use is supported.</li>
         * <li><strong>149</strong>: indicates whether transparent proxy mode is supported.</li>
         * <li><strong>150</strong>: indicates whether IPv6 is supported.</li>
         * <li><strong>151</strong>: indicates whether the proactive defense feature is supported.</li>
         * <li><strong>152</strong>: the number of proactive defense rules that can be configured.</li>
         * <li><strong>153</strong>: indicates whether HTTP 2.0 service protection is supported.</li>
         * <li><strong>154</strong>: indicates whether the domain name configuration feature is supported.</li>
         * <li><strong>155</strong>: indicates whether the asset discovery feature is supported.</li>
         * <li><strong>156</strong>: indicates whether pre-release testing specifications are available.</li>
         * <li><strong>157</strong>: indicates whether virtual exclusive clusters are supported.</li>
         * <li><strong>158</strong>: the number of ports supported by virtual exclusive clusters.</li>
         * <li><strong>159</strong>: indicates whether the account security feature is supported.</li>
         * <li><strong>160</strong>: the number of interfaces for account security protection.</li>
         * <li><strong>162</strong>: the number of whitelist rules that can be added.</li>
         * <li><strong>163</strong>: the number of custom protection rules.</li>
         * <li><strong>164</strong>: the number of IP blacklist rules.</li>
         * <li><strong>167</strong>: indicates whether custom scan protection configuration is supported.</li>
         * <li><strong>168</strong>: the number of Global Server Load Balancing (GSLB) protected domain names.</li>
         * <li><strong>169</strong>: indicates whether intelligent load balancing is supported.</li>
         * <li><strong>171</strong>: indicates whether the application protection feature is supported.</li>
         * <li><strong>172</strong>: the number of application protection rules.</li>
         * <li><strong>173</strong>: indicates whether the typical crawler behavior identification feature is supported.</li>
         * <li><strong>176</strong>: indicates whether the legitimate crawler identification feature is supported.</li>
         * <li><strong>177</strong>: indicates whether the crawler threat intelligence feature is supported.</li>
         * <li><strong>181</strong>: the number of traffic redirection configurations (each corresponding to a specific instance IP address and port) that can be added for transparent access.</li>
         * <li><strong>190</strong>: indicates whether HTTP flood attack prevention capabilities are supported.</li>
         * <li><strong>191</strong>: indicates whether account security defense capabilities are supported.</li>
         * <li><strong>192</strong>: indicates whether scan attack prevention capabilities are supported.</li>
         * <li><strong>193</strong>: indicates whether custom TLS security policy is supported.</li>
         * <li><strong>194</strong>: indicates whether advanced settings for custom TLS security policy are supported.</li>
         * <li><strong>196</strong>: indicates whether transparent access supports attaching any interface.</li>
         * <li><strong>199</strong>: indicates whether origin fetch over IPv6 is supported.</li>
         * <li><strong>200</strong>: indicates whether scenario-specific anti-crawler configuration is supported.</li>
         * <li><strong>201</strong>: the number of scenario-specific anti-crawler configurations.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>103</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The value that corresponds to the WAF instance specification code. The value can be <strong>true</strong> (yes) or <strong>false</strong> (no), or a specific number.</p>
         * <blockquote>
         * <p>For example, if <strong>Code</strong> is set to <strong>103</strong>, the <strong>Value</strong> is <strong>640</strong>. If <strong>Code</strong> is set to <strong>104</strong>, the <strong>Value</strong> is <strong>true</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>640</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos build(java.util.Map<String, ?> map) throws Exception {
            DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos self = new DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos();
            return TeaModel.build(map, self);
        }

        public DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DescribeInstanceSpecInfoResponseBodyInstanceSpecInfos setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
