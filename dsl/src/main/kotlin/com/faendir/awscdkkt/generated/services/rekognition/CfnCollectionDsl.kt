package com.faendir.awscdkkt.generated.services.rekognition

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.rekognition.CfnCollection
import software.amazon.awscdk.services.rekognition.CfnCollectionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCollection(
  id: String,
  props: CfnCollectionProps,
  initializer: @AwsCdkDsl CfnCollection.() -> Unit = {},
): CfnCollection = CfnCollection(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCollection(id: String, initializer: @AwsCdkDsl CfnCollection.Builder.() -> Unit = {}): CfnCollection = CfnCollection.Builder.create(this, id).apply(initializer).build()
