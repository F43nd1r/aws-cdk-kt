package com.faendir.awscdkkt.generated.services.iotfleetwise

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iotfleetwise.CfnModelManifest
import software.amazon.awscdk.services.iotfleetwise.CfnModelManifestProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnModelManifest(
  id: String,
  props: CfnModelManifestProps,
  initializer: @AwsCdkDsl CfnModelManifest.() -> Unit = {},
): CfnModelManifest = CfnModelManifest(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnModelManifest(id: String, initializer: @AwsCdkDsl CfnModelManifest.Builder.() -> Unit = {}): CfnModelManifest = CfnModelManifest.Builder.create(this, id).apply(initializer).build()
