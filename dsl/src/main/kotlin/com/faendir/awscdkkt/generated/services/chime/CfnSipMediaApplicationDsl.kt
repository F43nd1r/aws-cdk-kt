package com.faendir.awscdkkt.generated.services.chime

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.chime.CfnSipMediaApplication
import software.amazon.awscdk.services.chime.CfnSipMediaApplicationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSipMediaApplication(
  id: String,
  props: CfnSipMediaApplicationProps,
  initializer: @AwsCdkDsl CfnSipMediaApplication.() -> Unit = {},
): CfnSipMediaApplication = CfnSipMediaApplication(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSipMediaApplication(id: String, initializer: @AwsCdkDsl CfnSipMediaApplication.Builder.() -> Unit = {}): CfnSipMediaApplication = CfnSipMediaApplication.Builder.create(this, id).apply(initializer).build()
