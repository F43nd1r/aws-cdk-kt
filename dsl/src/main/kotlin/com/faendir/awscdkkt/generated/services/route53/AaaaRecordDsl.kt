package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.AaaaRecord
import software.amazon.awscdk.services.route53.AaaaRecordProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.aaaaRecord(
  id: String,
  props: AaaaRecordProps,
  initializer: @AwsCdkDsl AaaaRecord.() -> Unit = {},
): AaaaRecord = AaaaRecord(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildAaaaRecord(id: String, initializer: @AwsCdkDsl AaaaRecord.Builder.() -> Unit = {}): AaaaRecord = AaaaRecord.Builder.create(this, id).apply(initializer).build()
