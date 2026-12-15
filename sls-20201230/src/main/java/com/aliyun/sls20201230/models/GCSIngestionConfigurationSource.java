// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GCSIngestionConfigurationSource extends TeaModel {
    /**
     * <p>gcs AccessKey ID</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GOxxxxxxxxxxxxxxxxxxxxY4</p>
     */
    @NameInMap("accessKeyId")
    public String accessKeyId;

    /**
     * <p>gcs AccessKey Secret</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>4WgxxxxxxxxxxxxxxxxxxxxxxxxxxxxxY9SKycWj</p>
     */
    @NameInMap("accessKeySecret")
    public String accessKeySecret;

    /**
     * <p>The advanced parameter settings.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;test1&quot;: &quot;xxxxx&quot;}</p>
     */
    @NameInMap("advancedParameters")
    public java.util.Map<String, ?> advancedParameters;

    /**
     * <p>gcs bucket</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gcsbucket</p>
     */
    @NameInMap("bucket")
    public String bucket;

    /**
     * <p>The compression type. Valid values: none, snappy, and gzip.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>none</p>
     */
    @NameInMap("compressionCodec")
    public String compressionCodec;

    /**
     * <p>The encoding type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>UTF-8</p>
     */
    @NameInMap("encoding")
    public String encoding;

    /**
     * <p>The files modified before a specific time.</p>
     * 
     * <strong>example:</strong>
     * <p>1714360481</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The Google Cloud Storage (GCS) endpoint.</p>
     * <ul>
     * <li>By default, the global endpoint <a href="https://storage.googleapis.com">https://storage.googleapis.com</a> is used. Enter a custom endpoint if you have special requirements.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="https://storage.googleapis.com">https://storage.googleapis.com</a></p>
     */
    @NameInMap("endpoint")
    public String endpoint;

    /**
     * <p>The format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;type&quot;: &quot;Line&quot;
     * }</p>
     */
    @NameInMap("format")
    public java.util.Map<String, ?> format;

    /**
     * <p>The interval for checking new files.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5m</p>
     */
    @NameInMap("interval")
    public String interval;

    /**
     * <p>The regular expression filter for file paths.</p>
     * 
     * <strong>example:</strong>
     * <p>.*</p>
     */
    @NameInMap("pattern")
    public String pattern;

    /**
     * <p>The prefix filter for file paths.</p>
     * 
     * <strong>example:</strong>
     * <p>prefix</p>
     */
    @NameInMap("prefix")
    public String prefix;

    /**
     * <p>The ID of the write processor.</p>
     * 
     * <strong>example:</strong>
     * <p>ingest-processor-17568xxxxx-xxxxx1</p>
     */
    @NameInMap("processorId")
    public String processorId;

    /**
     * <p>The files modified after a specific time.</p>
     * 
     * <strong>example:</strong>
     * <p>1714274081</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The configuration to enable contextual query.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("tagPackId")
    public Boolean tagPackId;

    /**
     * <p>The time field to extract.</p>
     * 
     * <strong>example:</strong>
     * <p><strong>time</strong></p>
     */
    @NameInMap("timeField")
    public String timeField;

    /**
     * <p>The format of the time field.</p>
     * 
     * <strong>example:</strong>
     * <p>yyyy-MM-dd HH:mm:ss</p>
     */
    @NameInMap("timeFormat")
    public String timeFormat;

    /**
     * <p>The regular expression for time extraction.</p>
     * 
     * <strong>example:</strong>
     * <p>[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}</p>
     */
    @NameInMap("timePattern")
    public String timePattern;

    /**
     * <p>The time zone of the time field.</p>
     * 
     * <strong>example:</strong>
     * <p>GMT+08:00</p>
     */
    @NameInMap("timeZone")
    public String timeZone;

    public static GCSIngestionConfigurationSource build(java.util.Map<String, ?> map) throws Exception {
        GCSIngestionConfigurationSource self = new GCSIngestionConfigurationSource();
        return TeaModel.build(map, self);
    }

    public GCSIngestionConfigurationSource setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
        return this;
    }
    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public GCSIngestionConfigurationSource setAccessKeySecret(String accessKeySecret) {
        this.accessKeySecret = accessKeySecret;
        return this;
    }
    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    public GCSIngestionConfigurationSource setAdvancedParameters(java.util.Map<String, ?> advancedParameters) {
        this.advancedParameters = advancedParameters;
        return this;
    }
    public java.util.Map<String, ?> getAdvancedParameters() {
        return this.advancedParameters;
    }

    public GCSIngestionConfigurationSource setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }
    public String getBucket() {
        return this.bucket;
    }

    public GCSIngestionConfigurationSource setCompressionCodec(String compressionCodec) {
        this.compressionCodec = compressionCodec;
        return this;
    }
    public String getCompressionCodec() {
        return this.compressionCodec;
    }

    public GCSIngestionConfigurationSource setEncoding(String encoding) {
        this.encoding = encoding;
        return this;
    }
    public String getEncoding() {
        return this.encoding;
    }

    public GCSIngestionConfigurationSource setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GCSIngestionConfigurationSource setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public GCSIngestionConfigurationSource setFormat(java.util.Map<String, ?> format) {
        this.format = format;
        return this;
    }
    public java.util.Map<String, ?> getFormat() {
        return this.format;
    }

    public GCSIngestionConfigurationSource setInterval(String interval) {
        this.interval = interval;
        return this;
    }
    public String getInterval() {
        return this.interval;
    }

    public GCSIngestionConfigurationSource setPattern(String pattern) {
        this.pattern = pattern;
        return this;
    }
    public String getPattern() {
        return this.pattern;
    }

    public GCSIngestionConfigurationSource setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }
    public String getPrefix() {
        return this.prefix;
    }

    public GCSIngestionConfigurationSource setProcessorId(String processorId) {
        this.processorId = processorId;
        return this;
    }
    public String getProcessorId() {
        return this.processorId;
    }

    public GCSIngestionConfigurationSource setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public GCSIngestionConfigurationSource setTagPackId(Boolean tagPackId) {
        this.tagPackId = tagPackId;
        return this;
    }
    public Boolean getTagPackId() {
        return this.tagPackId;
    }

    public GCSIngestionConfigurationSource setTimeField(String timeField) {
        this.timeField = timeField;
        return this;
    }
    public String getTimeField() {
        return this.timeField;
    }

    public GCSIngestionConfigurationSource setTimeFormat(String timeFormat) {
        this.timeFormat = timeFormat;
        return this;
    }
    public String getTimeFormat() {
        return this.timeFormat;
    }

    public GCSIngestionConfigurationSource setTimePattern(String timePattern) {
        this.timePattern = timePattern;
        return this;
    }
    public String getTimePattern() {
        return this.timePattern;
    }

    public GCSIngestionConfigurationSource setTimeZone(String timeZone) {
        this.timeZone = timeZone;
        return this;
    }
    public String getTimeZone() {
        return this.timeZone;
    }

}
