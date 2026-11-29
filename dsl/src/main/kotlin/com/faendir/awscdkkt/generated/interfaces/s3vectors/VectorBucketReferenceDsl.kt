package com.faendir.awscdkkt.generated.interfaces.s3vectors

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.interfaces.s3vectors.VectorBucketReference

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildVectorBucketReference(initializer: @AwsCdkDsl VectorBucketReference.Builder.() -> Unit = {}): VectorBucketReference = VectorBucketReference.Builder().apply(initializer).build()
