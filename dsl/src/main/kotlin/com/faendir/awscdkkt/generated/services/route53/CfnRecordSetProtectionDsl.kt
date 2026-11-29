package com.faendir.awscdkkt.generated.services.route53

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.route53.CfnRecordSetProtection
import software.amazon.awscdk.services.route53.CfnRecordSetProtectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRecordSetProtection(
  id: String,
  props: CfnRecordSetProtectionProps,
  initializer: @AwsCdkDsl CfnRecordSetProtection.() -> Unit = {},
): CfnRecordSetProtection = CfnRecordSetProtection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRecordSetProtection(id: String, initializer: @AwsCdkDsl CfnRecordSetProtection.Builder.() -> Unit = {}): CfnRecordSetProtection = CfnRecordSetProtection.Builder.create(this, id).apply(initializer).build()
