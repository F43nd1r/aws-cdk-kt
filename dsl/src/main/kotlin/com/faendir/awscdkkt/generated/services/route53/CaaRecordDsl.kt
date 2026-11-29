package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CaaRecord
import software.amazon.awscdk.services.route53.CaaRecordProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.caaRecord(
  id: String,
  props: CaaRecordProps,
  initializer: @AwsCdkDsl CaaRecord.() -> Unit = {},
): CaaRecord = CaaRecord(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCaaRecord(id: String, initializer: @AwsCdkDsl CaaRecord.Builder.() -> Unit = {}): CaaRecord = CaaRecord.Builder.create(this, id).apply(initializer).build()
